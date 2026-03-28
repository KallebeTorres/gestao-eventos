package com.skg.gestao_eventos.dto.response;

import com.skg.gestao_eventos.entity.Evento;

import java.time.LocalDateTime;

public record RetornoEventoDTO (
        Long id,
        String titulo,
        String descricao,
        LocalDateTime dataInicio,
        LocalDateTime dataFim,
        String local,
        Integer vagasTotais,
        Integer vagasDisponiveis
){
    public RetornoEventoDTO(Evento evento){
        this(evento.getId(), evento.getTitulo(), evento.getDescricao(), evento.getDataInicio(), evento.getDataFim(), evento.getLocal(), evento.getVagasTotais(), evento.getVagasDisponiveis());
    }
}
