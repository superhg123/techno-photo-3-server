package com.zinnith.technophoto.service.interfaces;

import com.zinnith.technophoto.presentation.response.ChalanesResponse;

import java.util.List;

public interface UsuarioService {
    List<ChalanesResponse> obtenerChalanes();
}
