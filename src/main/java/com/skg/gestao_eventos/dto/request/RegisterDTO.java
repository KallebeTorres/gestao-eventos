package com.skg.gestao_eventos.dto.request;

import com.skg.gestao_eventos.enums.RoleUser;
import jakarta.persistence.Enumerated;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public record RegisterDTO (
        @Email
        @NotBlank
        String email,
        @NotBlank
        String nome,
        @NotBlank
        String senha
){
}
