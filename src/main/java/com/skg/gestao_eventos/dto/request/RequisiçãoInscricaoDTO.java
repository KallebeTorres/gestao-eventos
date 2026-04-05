package com.skg.gestao_eventos.dto.request;

import com.skg.gestao_eventos.enums.StatusInscricao;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDateTime;

public record RequisiçãoInscricaoDTO(
        @NotNull
        Long eventoId,
        @NotNull
        Long userId
){
}
