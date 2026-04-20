package com.zinnith.technophoto.service.impl;


import com.zinnith.technophoto.persistance.entity.Token;
import com.zinnith.technophoto.persistance.entity.Usuario;
import com.zinnith.technophoto.persistance.repository.TokenRepository;
import com.zinnith.technophoto.persistance.repository.UsuarioRepository;
import com.zinnith.technophoto.presentation.request.LoginRequest;
import com.zinnith.technophoto.presentation.request.RegisterRequest;
import com.zinnith.technophoto.presentation.response.RegisterResponse;
import com.zinnith.technophoto.presentation.response.TokenResponse;
import com.zinnith.technophoto.service.interfaces.AuthService;
import com.zinnith.technophoto.service.interfaces.JWTService;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {

    private final TokenRepository tokenRepository;
    private final UsuarioRepository usuarioRepository;
    private final JWTService jwtService;
    private final AuthenticationManager authenticationManager;
    private final PasswordEncoder passwordEncoder;
    private Logger logger = LoggerFactory.getLogger(AuthService.class);

    @Override
    public TokenResponse login(LoginRequest request) {
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.usuario(),
                        request.contrasenia()
                )
        );
        Usuario usuario = usuarioRepository.findByUsername(request.usuario()).orElseThrow();
        String jwtToken = jwtService.generarToken(usuario);
        String refreshToken = jwtService.generarTokenRefrescado(usuario);
        revocarTokensUsuario(usuario);

        return new TokenResponse(jwtToken);
    }

    @Override
    public RegisterResponse registrar(RegisterRequest request) {
        logger.debug("Iniciando registro de usuario");
        Usuario usuario = Usuario.builder()
                .contra(passwordEncoder.encode(request.password()))
                .username(request.username())
                .build();
        logger.debug("Usuario creado");
        usuarioRepository.save(usuario);
        logger.debug("Usuario almacenado");
        return new RegisterResponse();
    }

    private void revocarTokensUsuario(final Usuario usuario) {
        final List<Token> tokensValidos = tokenRepository.findAllByIdAndRevocadoAndExpirado(usuario.getId(), false, false);
        if(!tokensValidos.isEmpty()) {
            tokensValidos.forEach(token -> {
                token.setExpirado(true);
                token.setRevocado(true);
            });
            tokenRepository.saveAll(tokensValidos);
        }
    }

    private void guardarUsuarioToken(Usuario usuario, String jwtToken) {
        Token token = Token.builder()
                .usuario(usuario)
                .token(jwtToken)
                .tipoToken(Token.TipoToken.BEARER)
                .expirado(false)
                .revocado(false)
                .build();
        tokenRepository.save(token);
    }
}
