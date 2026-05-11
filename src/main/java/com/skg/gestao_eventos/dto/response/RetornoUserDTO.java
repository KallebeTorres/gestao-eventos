package com.skg.gestao_eventos.dto.response;

import com.skg.gestao_eventos.entity.User;
import com.skg.gestao_eventos.enums.RoleUser;

public record RetornoUserDTO (
        Long id,
        String nome,
        String email,
        RoleUser role
        ){
    public RetornoUserDTO(User user){
       this(user.getId(), user.getNome(), user.getEmail(), user.getRole());
    }
}
