package com.skg.gestao_eventos.dto.request;

import jakarta.validation.constraints.NotBlank;

public record AuthenticationDTO (@NotBlank String login, @NotBlank String password){
}
