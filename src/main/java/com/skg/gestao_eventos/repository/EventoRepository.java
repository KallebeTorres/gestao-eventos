package com.skg.gestao_eventos.repository;

import com.skg.gestao_eventos.entity.Evento;
import com.skg.gestao_eventos.enums.StatusEvento;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

public interface EventoRepository extends JpaRepository<Evento, Long> {
    List<Evento> findByStatusEvento(StatusEvento status);

    // Para ABERTO -> EM_ANDAMENTO (apenas se dataFim for depois da dataInício)
    @Modifying
    @Transactional
    @Query("UPDATE Evento e SET e.statusEvento = :novoStatus " +
            "WHERE e.statusEvento = :statusAtual " +
            "AND e.dataInicio <= :agora " +
            "AND e.dataFim > e.dataInicio") // Só atualiza se as datas forem consistentes
    int atualizarStatusParaEmAndamento(@Param("agora") LocalDateTime agora,
                                       @Param("statusAtual") StatusEvento statusAtual,
                                       @Param("novoStatus") StatusEvento novoStatus);

    // Para EM_ANDAMENTO -> ENCERRADO
    @Modifying
    @Transactional
    @Query("UPDATE Evento e SET e.statusEvento = :novoStatus " +
            "WHERE e.statusEvento = :statusAtual " +
            "AND e.dataFim <= :agora")
    int atualizarStatusParaEncerrado(@Param("agora") LocalDateTime agora,
                                     @Param("statusAtual") StatusEvento statusAtual,
                                     @Param("novoStatus") StatusEvento novoStatus);

    // Método auxiliar para encontrar eventos inconsistentes (opcional - apenas para monitoramento)
    @Query("SELECT e FROM Evento e WHERE e.dataFim < e.dataInicio")
    List<Evento> encontrarEventosComDatasInconsistentes();
}