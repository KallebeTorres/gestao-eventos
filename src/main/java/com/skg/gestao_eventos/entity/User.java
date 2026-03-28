package com.skg.gestao_eventos.entity;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.skg.gestao_eventos.dto.request.RequisiçãoUserDTO;
import com.skg.gestao_eventos.dto.update.AtualizarUserDTO;
import com.skg.gestao_eventos.enums.RoleUser;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.Set;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Entity
@Table(name = "tb_users")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nome;
    @Column(unique = true)
    private String email;
    private String senha;
    @Enumerated(EnumType.STRING)
    private RoleUser role;

    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    @OneToMany(mappedBy = "organizador", fetch = FetchType.LAZY)
    private Set<Evento> eventos;

    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    @OneToMany(mappedBy = "user", fetch = FetchType.LAZY)
    private Set<Inscricao> inscricoes;

    public User(RequisiçãoUserDTO requisiçãoUserDTO) {
        this.nome = requisiçãoUserDTO.nome();
        this.email = requisiçãoUserDTO.email();
        this.senha = requisiçãoUserDTO.senha();
        this.role = requisiçãoUserDTO.role();
    }

    public void atualizarInformacoes(AtualizarUserDTO atualizarUserDTO){
        if (atualizarUserDTO.nome()!=null){
            this.nome = atualizarUserDTO.nome();
        }
        if (atualizarUserDTO.email()!=null){
            this.email = atualizarUserDTO.email();
        }
        if (atualizarUserDTO.senha()!=null){
            this.senha = atualizarUserDTO.senha();
        }
        if (atualizarUserDTO.role()!=null){
            this.role = atualizarUserDTO.role();
        }
    }
}
