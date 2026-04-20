package com.zinnith.technophoto.service.impl;

import com.zinnith.technophoto.persistance.entity.Usuario;
import com.zinnith.technophoto.persistance.repository.UsuarioRepository;
import com.zinnith.technophoto.presentation.response.ChalanesResponse;
import com.zinnith.technophoto.service.interfaces.UsuarioService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@RequiredArgsConstructor
@Service
public class UsuarioServiceImpl implements UsuarioService {
    private final UsuarioRepository usuarioRepository;
    @Override
    public List<ChalanesResponse> obtenerChalanes() {
        List<Usuario> usuarios = usuarioRepository.findAll();
        return usuarios.stream().map((usuario -> new ChalanesResponse(usuario.getNombre()))).toList();
    }
}
