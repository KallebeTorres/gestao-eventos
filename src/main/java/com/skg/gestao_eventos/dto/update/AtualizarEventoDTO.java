package com.skg.gestao_eventos.dto.update;

import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDateTime;

public record AtualizarEventoDTO(
        String titulo,
        String descricao,
        LocalDateTime dataFim,
        String local,
        Integer vagasTotais,
        Integer vagasDisponiveis
) {
}
