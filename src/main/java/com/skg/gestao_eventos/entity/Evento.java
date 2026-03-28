package com.skg.gestao_eventos.entity;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.skg.gestao_eventos.dto.request.RequisiçãoEventoDTO;
import com.skg.gestao_eventos.dto.update.AtualizarEventoDTO;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.Set;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Entity
@Table(name = "tb_eventos")
public class Evento {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String titulo;
    @Column(columnDefinition = "TEXT")
    private String descricao;
    private LocalDateTime dataInicio;
    private LocalDateTime dataFim;
    private String local;
    private Integer vagasTotais;
    private Integer vagasDisponiveis;

    @ManyToOne
    @JoinColumn(name = "organizador_id")
    private User organizador;

    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    @OneToMany(mappedBy = "evento", fetch = FetchType.LAZY)
    private Set<Inscricao> inscricoes;

    public Evento(RequisiçãoEventoDTO requisiçãoEventoDTO) {
        this.titulo = requisiçãoEventoDTO.titulo();
        this.descricao = requisiçãoEventoDTO.descricao();
        this.dataInicio = requisiçãoEventoDTO.dataInicio();
        this.dataFim = requisiçãoEventoDTO.dataFim();
        this.local = requisiçãoEventoDTO.local();
        this.vagasTotais = requisiçãoEventoDTO.vagasTotais();
        this.vagasDisponiveis = requisiçãoEventoDTO.vagasDisponiveis();
    }

    public void atualizarInformacoes(AtualizarEventoDTO atualizarEventoDTO) {
        if (atualizarEventoDTO.titulo() != null){
            this.titulo = atualizarEventoDTO.titulo();
        }

        if (atualizarEventoDTO.descricao() != null){
            this.descricao = atualizarEventoDTO.descricao();
        }

        if (atualizarEventoDTO.dataFim() != null){
            this.dataFim = atualizarEventoDTO.dataFim();
        }

        if (atualizarEventoDTO.local() != null){
            this.local = atualizarEventoDTO.local();
        }

        if (atualizarEventoDTO.vagasTotais() != null){
            this.vagasTotais = atualizarEventoDTO.vagasTotais();
        }

        if (atualizarEventoDTO.vagasDisponiveis() != null){
            this.vagasDisponiveis = atualizarEventoDTO.vagasDisponiveis();
        }
    }
}
