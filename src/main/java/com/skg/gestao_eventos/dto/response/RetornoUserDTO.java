package com.skg.gestao_eventos.dto.response;

import com.skg.gestao_eventos.entity.User;
import com.skg.gestao_eventos.enums.RoleUser;

public record RetornoUserDTO (
        Long id,
        String nome,
        String email,
        String senha,
        RoleUser role
        ){
    public RetornoUserDTO(User user){
       this(user.getId(), user.getNome(), user.getEmail(), user.getSenha(), user.getRole());
    }
}
