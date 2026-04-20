package com.zinnith.technophoto.presentation.controller;


import com.zinnith.technophoto.presentation.response.ChalanesResponse;
import com.zinnith.technophoto.service.interfaces.UsuarioService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@CrossOrigin
@RequestMapping("/v1/usuario")
@RequiredArgsConstructor
public class UsuarioController {

    private final UsuarioService usuarioService;

    @GetMapping("")
    public ResponseEntity<List<ChalanesResponse>> obtenerChalanes() {
        return ResponseEntity.ok(usuarioService.obtenerChalanes());
    }
}
