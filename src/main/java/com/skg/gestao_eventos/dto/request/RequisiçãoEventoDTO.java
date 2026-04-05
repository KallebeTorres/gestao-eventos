package com.skg.gestao_eventos.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDateTime;

public record RequisiçãoEventoDTO(
        @NotBlank
        String titulo,
        @NotBlank
        String descricao,
        @NotNull
        LocalDateTime dataInicio,
        @NotNull
        LocalDateTime dataFim,
        @NotBlank
        String local,
        @NotNull
        Integer vagasTotais

        ) {
}
