package com.skg.gestao_eventos.dto.request;

import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDateTime;

public record RequisiçãoEventoDTO(
        @NotBlank
        String titulo,
        @NotBlank
        String descricao,
        @NotNull
        @Future(message = "Data de início deve ser no futuro")
        LocalDateTime dataInicio,
        @NotNull
        @Future(message = "Data de fim deve ser no futuro")
        LocalDateTime dataFim,
        @NotBlank
        String local,
        @NotNull
        Integer vagasTotais

        ) {
}
