package com.skg.gestao_eventos.dto.response;

import com.skg.gestao_eventos.entity.Inscricao;
import com.skg.gestao_eventos.enums.StatusInscricao;

import java.time.LocalDateTime;

public record RetornoInscricaoDTO (
        Long id,
        LocalDateTime dataInscricao,
        StatusInscricao status
){
    public RetornoInscricaoDTO(Inscricao inscricao){
        this(inscricao.getId(), inscricao.getDataInscricao(), inscricao.getStatus());
    }
}
