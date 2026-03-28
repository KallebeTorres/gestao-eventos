package com.skg.gestao_eventos.dto.request;

import com.skg.gestao_eventos.enums.RoleUser;
import jakarta.persistence.Enumerated;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.util.Set;

public record RequisiçãoUserDTO(
        @NotBlank
        String nome,
        @NotBlank
        String email,
        @NotBlank
        String senha,
        @Enumerated
        RoleUser role,
        @NotNull
        Set<Long> eventos,
        @NotNull
        Set<Long> inscricoes
) {
}
