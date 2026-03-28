package com.skg.gestao_eventos.dto.update;

import com.skg.gestao_eventos.enums.RoleUser;
import jakarta.validation.constraints.NotNull;

import java.util.Set;

public record AtualizarUserDTO (
        @NotNull
        Long id,
        String nome,
        String email,
        String senha,
        RoleUser role,
        Set<Long> eventos,
        Set<Long> inscricoes
){
}
