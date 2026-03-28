package com.skg.gestao_eventos.service;

import com.skg.gestao_eventos.dto.request.RequisiçãoInscricaoDTO;
import com.skg.gestao_eventos.dto.response.RetornoInscricaoDTO;
import com.skg.gestao_eventos.entity.Inscricao;
import com.skg.gestao_eventos.exceptions.DataBaseException;
import com.skg.gestao_eventos.exceptions.EntityNotFoundException;
import com.skg.gestao_eventos.repository.InscricaoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class InscricaoService {
    @Autowired
    private InscricaoRepository inscricaoRepository;

    @Transactional
    public RetornoInscricaoDTO salvarInscricao(RequisiçãoInscricaoDTO requisiçãoInscricaoDTO){
        var Inscricao = inscricaoRepository.save(new Inscricao(requisiçãoInscricaoDTO));
        return new RetornoInscricaoDTO(Inscricao);
    }
    @Transactional(readOnly = true)
    public List<RetornoInscricaoDTO> retornarListaInscricao(){
        var listaInscricao = inscricaoRepository.findAll().stream().map(RetornoInscricaoDTO::new).toList();
        return listaInscricao;
    }
    @Transactional(readOnly = true)
    public RetornoInscricaoDTO retornoInscricaoId(Long id){
        var InscricaoId = inscricaoRepository.findById(id)
                .orElseThrow(()-> new EntityNotFoundException("inscricao com id"+id+"não encontrado"));
        return new RetornoInscricaoDTO(InscricaoId);
    }
    @Transactional
    public void deletarInscricao(Long id){
        if (!inscricaoRepository.existsById(id)){
            throw new EntityNotFoundException("inscricao com id"+id+"não encontrado");
        }
        try {
            inscricaoRepository.deleteById(id);
        }catch (DataIntegrityViolationException e){
            throw new DataBaseException("não foi possível excluir a inscricao com id" +id+" ela pode estar vinculada a outros registros");
        }
    }
}

