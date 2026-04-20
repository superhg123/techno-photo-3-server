package com.zinnith.technophoto.config;

import com.zinnith.technophoto.persistance.entity.Token;
import com.zinnith.technophoto.persistance.entity.Usuario;
import com.zinnith.technophoto.persistance.repository.TokenRepository;
import com.zinnith.technophoto.persistance.repository.UsuarioRepository;
import com.zinnith.technophoto.service.interfaces.JWTService;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import lombok.RequiredArgsConstructor;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpHeaders;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.Optional;

@Component
@RequiredArgsConstructor
public class JwtAuthfilter extends OncePerRequestFilter {

    private final JWTService jwtService;
    private final UserDetailsService userDetailsService;
    private final TokenRepository tokenRepository;
    private final UsuarioRepository usuarioRepository;
    private Logger logger = LoggerFactory.getLogger(JwtAuthfilter.class);

    @Override
    protected void doFilterInternal(HttpServletRequest request,
                                    HttpServletResponse response,
                                    FilterChain filterChain) throws ServletException, IOException {

        if(request.getServletPath().contains("/auth")) {
            filterChain.doFilter(request, response);
            return;
        }

        logger.debug("Entrando al security filter chain");

        final String authHeader = request.getHeader(HttpHeaders.AUTHORIZATION);
        if(authHeader == null || !authHeader.startsWith("Bearer ")) {
            filterChain.doFilter(request, response);
            return;
        }

        logger.debug("Validando tipo de token Bearer");

        final String jwtToken = authHeader.substring(7);

        logger.debug("Token: {}", jwtToken);
        final String username = jwtService.extraerUsername(jwtToken);

        logger.debug("Datos de usuario \nToken: {}\nUsuario:{}", jwtToken, username);
        if(username == null || SecurityContextHolder.getContext().getAuthentication() != null) {
            filterChain.doFilter(request,response);
            return;
        }

//        final Token token = tokenRepository.findByToken(jwtToken).orElse(null);
//
//        if(token == null || token.isExpirado() || token.isRevocado()) {
//            filterChain.doFilter(request,response);
//            return;
//        }
//        logger.debug("Token registrado: {}", token.getId());

        final UserDetails userDetails = userDetailsService.loadUserByUsername(username);
        final Optional<Usuario> usuario = usuarioRepository.findByUsername(username);
        if(usuario.isEmpty()) {
            filterChain.doFilter(request,response);
            return;
        }

        final boolean tokenValido = jwtService.tokenValido(jwtToken, usuario.get());
        System.out.println("Token valido: " + tokenValido);

        if(!tokenValido) {
            filterChain.doFilter(request,response);
            return;
        }

        var authToken = new UsernamePasswordAuthenticationToken(
                userDetails,
                null,
                userDetails.getAuthorities()
        );

        System.out.printf("Permisos del usuario: %s\n", userDetails.getAuthorities());

        authToken.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
        SecurityContextHolder.getContext().setAuthentication(authToken);

        filterChain.doFilter(request,response);

    }
}
