package com.zinnith.technophoto.persistance.entity;


import jakarta.persistence.*;
import lombok.*;

import java.util.UUID;

@Entity
@Getter
@Setter
@Builder
@Table(name = "token")
@NoArgsConstructor
@AllArgsConstructor
public class Token {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;
    @Enumerated(EnumType.STRING)
    private TipoToken tipoToken = TipoToken.BEARER;
    private boolean revocado;
    private boolean expirado;
    private String token;

    @ManyToOne
    @JoinColumn(name = "id_usuario")
    private Usuario usuario;


    public enum TipoToken {
        BEARER
    }
}


