package com.zinnith.technophoto.persistance.repository;

import com.zinnith.technophoto.persistance.entity.Usuario;
import lombok.NonNull;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface UsuarioRepository extends JpaRepository<@NonNull Usuario, @NonNull UUID> {
    Optional<Usuario> findByUsername(String username);
}
