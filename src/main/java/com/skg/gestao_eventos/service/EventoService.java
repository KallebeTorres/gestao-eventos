package com.skg.gestao_eventos.service;

import com.skg.gestao_eventos.dto.request.RequisiçãoEventoDTO;
import com.skg.gestao_eventos.dto.response.RetornoEventoDTO;
import com.skg.gestao_eventos.dto.update.AtualizarEventoDTO;
import com.skg.gestao_eventos.entity.Evento;
import com.skg.gestao_eventos.exceptions.DataBaseException;
import com.skg.gestao_eventos.exceptions.EntityNotFoundException;
import com.skg.gestao_eventos.repository.EventoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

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
    public RetornoEventoDTO retornoEventoId(Long id){
        var eventoId = eventoRepository.findById(id)
                .orElseThrow(()-> new EntityNotFoundException("evento com id"+id+"não encontrado"));
        return new RetornoEventoDTO(eventoId);
    }
    @Transactional
    public RetornoEventoDTO atualizarEvento(Long id, AtualizarEventoDTO atualizarEventoDTO){
        var evento = eventoRepository.findById(id)
                .orElseThrow(()-> new EntityNotFoundException("evento com id"+id+"não encontrado"));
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

