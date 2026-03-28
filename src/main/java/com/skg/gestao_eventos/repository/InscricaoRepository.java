package com.skg.gestao_eventos.repository;

import com.skg.gestao_eventos.entity.Inscricao;
import org.springframework.data.jpa.repository.JpaRepository;

public interface InscricaoRepository extends JpaRepository<Inscricao, Long> {
}
