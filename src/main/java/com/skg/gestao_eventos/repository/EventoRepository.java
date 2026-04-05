package com.skg.gestao_eventos.repository;

import com.skg.gestao_eventos.entity.Evento;
import com.skg.gestao_eventos.enums.StatusEvento;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface EventoRepository extends JpaRepository<Evento, Long> {
    List<Evento> findByStatusEvento(StatusEvento status);
}
