package com.skg.gestao_eventos.service;

import com.skg.gestao_eventos.enums.StatusEvento;
import com.skg.gestao_eventos.exceptions.BusinessException;
import com.skg.gestao_eventos.repository.EventoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

@Service
public class EventoScheduler {
    @Autowired
    private EventoRepository eventoRepository;

    @Scheduled(cron = "0 * * * * *")
    @Transactional
    public void atualizarStatusEventos() {
        var eventos = eventoRepository.findAll();
        LocalDateTime agora = LocalDateTime.now();

        for (var evento : eventos) {

            if (agora.isAfter(evento.getDataFim())) {
                evento.setStatusEvento(StatusEvento.ENCERRADO);
            }

            else if (agora.isAfter(evento.getDataInicio())) {
                evento.setStatusEvento(StatusEvento.EM_ANDAMENTO);
            }

            else if (agora.isAfter(evento.getDataAberturaInscricao())) {
                evento.setStatusEvento(StatusEvento.ABERTO);
            }
        }
    }
}
