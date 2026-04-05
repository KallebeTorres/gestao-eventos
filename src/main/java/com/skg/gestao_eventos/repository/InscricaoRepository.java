package com.skg.gestao_eventos.repository;

import com.skg.gestao_eventos.entity.Inscricao;
import com.skg.gestao_eventos.enums.StatusInscricao;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface InscricaoRepository extends JpaRepository<Inscricao, Long> {
    Boolean existsByUserIdAndEventoId(Long UserId, Long EventoId);

    Optional<Inscricao> findFirstByEventoIdAndStatusOrderByDataInscricaoAsc(Long id, StatusInscricao statusInscricao);
}
