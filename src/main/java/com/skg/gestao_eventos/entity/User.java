package com.skg.gestao_eventos.entity;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.skg.gestao_eventos.dto.request.RegisterDTO;
import com.skg.gestao_eventos.dto.request.RequisiçãoUserDTO;
import com.skg.gestao_eventos.dto.update.AtualizarUserDTO;
import com.skg.gestao_eventos.enums.RoleUser;
import jakarta.persistence.*;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.jspecify.annotations.Nullable;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Collection;
import java.util.List;
import java.util.Set;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Entity
@Table(name = "tb_users")
public class User implements UserDetails {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(unique = true)
    private String email;
    private String nome;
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
        this.role = RoleUser.PARTICIPANTE;
    }

    public User(@Valid RegisterDTO registerDTO) {
        this.email = registerDTO.email();
        this.nome = registerDTO.nome();
        this.role = RoleUser.PARTICIPANTE;
    }

    public void atualizarInformacoes(@Valid AtualizarUserDTO atualizarUserDTO){
        if (atualizarUserDTO.nome()!=null){
            this.nome = atualizarUserDTO.nome();
        }
        if (atualizarUserDTO.email()!=null){
            this.email = atualizarUserDTO.email();
        }
    }

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        if(this.role == RoleUser.ADMIN){
            return List.of(new SimpleGrantedAuthority("ROLE_ADMIN"), new SimpleGrantedAuthority("ROLE_USER"));
        }else{
            return List.of(new SimpleGrantedAuthority("ROLE_USER"));
        }
    }

    @Override
    public @Nullable String getPassword() {
        return senha;
    }

    @Override
    public String getUsername() {
        return email;
    }

    @Override
    public boolean isAccountNonExpired() {
        return true;
    }

    @Override
    public boolean isAccountNonLocked() {
        return true;
    }

    @Override
    public boolean isCredentialsNonExpired() {
        return true;
    }

    @Override
    public boolean isEnabled() {
        return true;
    }
}
