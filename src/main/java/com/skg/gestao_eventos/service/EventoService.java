package com.skg.gestao_eventos.service;

import com.skg.gestao_eventos.dto.request.RequisiçãoEventoDTO;
import com.skg.gestao_eventos.dto.response.RetornoEventoDTO;
import com.skg.gestao_eventos.dto.response.RetornoStatusEventosDTO;
import com.skg.gestao_eventos.dto.update.AtualizarEventoDTO;
import com.skg.gestao_eventos.entity.Evento;
import com.skg.gestao_eventos.enums.StatusEvento;
import com.skg.gestao_eventos.exceptions.BusinessException;
import com.skg.gestao_eventos.exceptions.DataBaseException;
import com.skg.gestao_eventos.exceptions.EntityNotFoundException;
import com.skg.gestao_eventos.repository.EventoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class EventoService {
    @Autowired
    private EventoRepository eventoRepository;

    @Transactional
    public RetornoEventoDTO salvarEvento(RequisiçãoEventoDTO requisiçãoEventoDTO){
        var evento = eventoRepository.save(new Evento(requisiçãoEventoDTO));
        return new RetornoEventoDTO(evento);
    }
    @Transactional(readOnly = true)
    public List<RetornoEventoDTO> retornarListaEvento(){
        var listaEvento = eventoRepository.findAll().stream().map(RetornoEventoDTO::new).toList();
        return listaEvento;
    }
    @Transactional(readOnly = true)
    public List<RetornoStatusEventosDTO> listarEventosAbertos() {
        var evento = eventoRepository.findByStatusEvento(StatusEvento.ABERTO).stream().map(RetornoStatusEventosDTO::new).toList();
        return evento;
    }
    @Transactional(readOnly = true)
    public List<RetornoStatusEventosDTO> listarEventosEmAndamentos(){
        var evento = eventoRepository.findByStatusEvento(StatusEvento.EM_ANDAMENTO).stream().map(RetornoStatusEventosDTO::new).toList();
        return evento;
    }
    @Transactional(readOnly = true)
    public List<RetornoStatusEventosDTO> listarEventosEncerrados(){
        var evento = eventoRepository.findByStatusEvento(StatusEvento.ENCERRADO).stream().map(RetornoStatusEventosDTO::new).toList();
        return evento;
    }
    @Transactional(readOnly = true)
    public RetornoEventoDTO retornoEventoId(Long id){
        var eventoId = eventoRepository.findById(id)
                .orElseThrow(()-> new EntityNotFoundException("evento com id"+id+"não encontrado"));
        return new RetornoEventoDTO(eventoId);
    }
    @Transactional
    public RetornoEventoDTO atualizarEvento(Long id, AtualizarEventoDTO atualizarEventoDTO){
        var evento = eventoRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("evento com id " + id + " não encontrado"));

        if (atualizarEventoDTO.dataFim() != null) {
            LocalDateTime novaDataFim = atualizarEventoDTO.dataFim();
            LocalDateTime agora = LocalDateTime.now();

            if (novaDataFim.isBefore(agora)) {
                throw new BusinessException("Data de fim não pode ser no passado");
            }

            if (novaDataFim.isBefore(evento.getDataInicio())) {
                throw new BusinessException("Data de fim não pode ser anterior à data de início");
            }

            if (novaDataFim.isBefore(evento.getDataFim())) {
                throw new BusinessException("Data de fim não pode ser reduzida");
            }
        }

        evento.atualizarInformacoes(atualizarEventoDTO);

        return new RetornoEventoDTO(evento);
    }
    @Transactional
    public void deletarEvento(Long id){
        if (!eventoRepository.existsById(id)){
            throw new EntityNotFoundException("evento com id"+id+"não encontrado");
        }
        try {
            eventoRepository.deleteById(id);
        }catch (DataIntegrityViolationException e){
            throw new DataBaseException("não foi possível excluir o evento com id" +id+" ela pode estar vinculada a outros registros");
        }
    }
}

