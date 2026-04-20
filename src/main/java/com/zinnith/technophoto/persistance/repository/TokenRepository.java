package com.zinnith.technophoto.persistance.repository;

import com.zinnith.technophoto.persistance.entity.Token;
import lombok.NonNull;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface TokenRepository extends JpaRepository<@NonNull Token, @NonNull UUID> {
    List<Token> findAllByIdAndRevocadoAndExpirado(UUID id, boolean revocado, boolean expirado);
    Optional<Token> findByToken(String token);
}
