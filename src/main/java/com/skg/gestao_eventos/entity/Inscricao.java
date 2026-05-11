package com.skg.gestao_eventos.entity;

import com.skg.gestao_eventos.dto.request.RequisiçãoInscricaoDTO;
import com.skg.gestao_eventos.enums.StatusInscricao;
import com.skg.gestao_eventos.enums.StatusPresenca;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Entity
@Table(name = "tb_inscricoes")
public class Inscricao {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private LocalDateTime dataInscricao;
    @Enumerated(EnumType.STRING)
    private StatusInscricao status;
    @Enumerated(EnumType.STRING)
    private StatusPresenca statusPresenca;
    private Boolean checkInRealizado;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;

    @ManyToOne
    @JoinColumn(name = "evento_id")
    private Evento evento;

}
