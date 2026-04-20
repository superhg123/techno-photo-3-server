package com.zinnith.technophoto.persistance.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Data
public class Notificacion {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;
    private String titulo;
    private String subtitlo;
    private Boolean activo;
    private LocalDateTime fechaEmision;
    @ManyToOne
    private Usuario usuario;

    @PrePersist
    private void init() {
        this.activo = true;
        this.fechaEmision = LocalDateTime.now();
    }
}
