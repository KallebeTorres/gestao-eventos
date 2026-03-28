package com.skg.gestao_eventos.repository;

import com.skg.gestao_eventos.entity.Evento;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EventoRepository extends JpaRepository<Evento, Long> {
}
