package com.skg.gestao_eventos.dto.response;

import com.skg.gestao_eventos.entity.Evento;
import com.skg.gestao_eventos.enums.StatusEvento;
import jakarta.persistence.Enumerated;

public record RetornoStatusEventosDTO (
        @Enumerated
        StatusEvento statusEvento
){
    public RetornoStatusEventosDTO(Evento evento){
        this(evento.getStatusEvento());
    }
}
