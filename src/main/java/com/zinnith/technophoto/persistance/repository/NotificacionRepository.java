package com.zinnith.technophoto.persistance.repository;

import com.zinnith.technophoto.persistance.entity.Notificacion;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface NotificacionRepository extends JpaRepository<Notificacion, UUID> {
    Page<Notificacion> findAllByUsuarioIdOrderByFechaEmision(UUID usuarioId, Pageable pageable);
}
