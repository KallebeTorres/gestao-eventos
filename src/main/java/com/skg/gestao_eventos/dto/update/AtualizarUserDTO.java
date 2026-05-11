package com.skg.gestao_eventos.dto.update;

import com.skg.gestao_eventos.enums.RoleUser;
import jakarta.validation.constraints.NotNull;

import java.util.Set;

public record AtualizarUserDTO (
        String nome,
        String email,
        String senha
){
}
