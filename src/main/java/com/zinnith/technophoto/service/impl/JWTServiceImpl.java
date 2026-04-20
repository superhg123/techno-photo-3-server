package com.zinnith.technophoto.service.impl;

import com.zinnith.technophoto.persistance.entity.Usuario;
import com.zinnith.technophoto.service.interfaces.JWTService;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import java.security.Key;
import java.security.PrivateKey;
import java.util.Date;
import java.util.Map;

@Service
public class JWTServiceImpl implements JWTService {

    @Value("${application.security.jwt.secret-key}")
    private String secretKey;

    @Value("${application.security.jwt.expiration}")
    private long jwtExpiration;

    @Value("${application.security.jwt.refresh-token.expiration}")
    private long refreshExp;

    @Override
    public String generarToken(final Usuario usuario) {
        return construirToken(usuario, jwtExpiration);
    }

    @Override
    public String generarTokenRefrescado(final Usuario usuario) {
        return construirToken(usuario, refreshExp);
    }

    @Override
    public String extraerUsername(String token) {
        return extraerTodosLosClaims(token).getSubject();
    }

    @Override
    public boolean tokenValido(String jwtToken, Usuario usuario) {
        final String username = extraerUsername(jwtToken);
        return (username.equals(usuario.getUsername()));
    }

    private String construirToken(final Usuario usuario, final long exp) {
        return Jwts.builder()
                .setId(String.valueOf(usuario.getId()))
                .setClaims(Map.of("name", usuario.getUsername()))
                .setSubject(usuario.getUsername())
                .setIssuedAt(new Date(System.currentTimeMillis()))
                .setExpiration(new Date(System.currentTimeMillis() + exp))
                .signWith(obtenerLlave(), SignatureAlgorithm.HS256)
                .compact();
    }

    private Key obtenerLlave() {
        byte[] keyBytes = Decoders.BASE64.decode(secretKey);
        return Keys.hmacShaKeyFor(keyBytes);
    }

    private Claims extraerTodosLosClaims(String token) {
        return Jwts.parserBuilder()
                .setSigningKey(obtenerLlave())
                .build()
                .parseClaimsJws(token) // CORREGIDO: parseClaimsJws (Firmado)
                .getBody();
    }
}
