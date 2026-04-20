package com.zinnith.technophoto.service.interfaces;

import com.zinnith.technophoto.persistance.entity.Usuario;

public interface JWTService {
    String generarToken(final Usuario usuario);
    String generarTokenRefrescado(final Usuario usuario);
    String extraerUsername(final String token);
    boolean tokenValido(String jwtToken, Usuario usuario);
}
