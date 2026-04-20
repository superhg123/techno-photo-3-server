package com.zinnith.technophoto.persistance.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.Data;

import java.time.LocalTime;

@Entity
@Data
public class Entrega {
    @Id
    private Long id;
    private String escuela;
    private String tipo;
    private LocalTime fechaEntrega;

}
