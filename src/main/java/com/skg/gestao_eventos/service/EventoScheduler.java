package com.skg.gestao_eventos.service;

import com.skg.gestao_eventos.enums.StatusEvento;
import com.skg.gestao_eventos.repository.EventoRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

@Slf4j
@Service
public class EventoScheduler {
    @Autowired
    private EventoRepository eventoRepository;

    @Scheduled(cron = "0 * * * * *") // A cada minuto
    @Transactional
    public void atualizarStatusEventos() {
        LocalDateTime agora = LocalDateTime.now();

        // 1️⃣ Eventos ABERTOS -> EM_ANDAMENTO (dataInício chegou)
        int eventosEmAndamento = eventoRepository.atualizarStatusParaEmAndamento(
                agora,
                StatusEvento.ABERTO,
                StatusEvento.EM_ANDAMENTO
        );

        // 2️⃣ Eventos EM_ANDAMENTO -> ENCERRADO (dataFim chegou)
        int eventosEncerrados = eventoRepository.atualizarStatusParaEncerrado(
                agora,
                StatusEvento.EM_ANDAMENTO,
                StatusEvento.ENCERRADO
        );

        // 3️⃣ Eventos ABERTOS que já passaram da dataFim -> ENCERRADO (correção de lacuna)
        int eventosAbertosEncerrados = eventoRepository.atualizarStatusParaEncerrado(
                agora,
                StatusEvento.ABERTO,
                StatusEvento.ENCERRADO
        );

        // Log informativo
        if (eventosEmAndamento > 0 || eventosEncerrados > 0 || eventosAbertosEncerrados > 0) {
            log.info("📊 Scheduler: ABERTO→ANDAMENTO={}, ANDAMENTO→ENCERRADO={}, ABERTO→ENCERRADO={}",
                    eventosEmAndamento, eventosEncerrados, eventosAbertosEncerrados);

            if (eventosAbertosEncerrados > 0) {
                log.warn("⚠️ Eventos foram de ABERTO direto para ENCERRADO - Verificar consistência dos dados");
            }
        }
    }
}