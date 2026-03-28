package com.skg.gestao_eventos.service;

import com.skg.gestao_eventos.dto.request.RequisiçãoUserDTO;
import com.skg.gestao_eventos.dto.response.RetornoUserDTO;
import com.skg.gestao_eventos.dto.update.AtualizarUserDTO;
import com.skg.gestao_eventos.entity.User;
import com.skg.gestao_eventos.exceptions.DataBaseException;
import com.skg.gestao_eventos.exceptions.EntityNotFoundException;
import com.skg.gestao_eventos.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class UserService {
    @Autowired
    private UserRepository userRepository;

    @Transactional
    public RetornoUserDTO salvarUser(RequisiçãoUserDTO requisiçãoUserDTO){
        var user = userRepository.save(new User(requisiçãoUserDTO));
        return new RetornoUserDTO(user);
    }
    @Transactional(readOnly = true)
    public List<RetornoUserDTO> retornarListaUser(){
        var listaUser = userRepository.findAll().stream().map(RetornoUserDTO::new).toList();
        return listaUser;
    }
    @Transactional(readOnly = true)
    public RetornoUserDTO retornoUserId(Long id){
        var userId = userRepository.findById(id)
                .orElseThrow(()-> new EntityNotFoundException("user com id"+id+"não encontrado"));
        return new RetornoUserDTO(userId);
    }
    @Transactional
    public RetornoUserDTO atualizarUser(Long id, AtualizarUserDTO atualizarUserDTO){
        var user = userRepository.findById(id)
                .orElseThrow(()-> new EntityNotFoundException("user com id"+id+"não encontrado"));
        user.atualizarInformacoes(atualizarUserDTO);
        return new RetornoUserDTO(user);
    }
    @Transactional
    public void deletarUser(Long id){
        if (!userRepository.existsById(id)){
            throw new EntityNotFoundException("user com id"+id+"não encontrado");
        }
        try {
            userRepository.deleteById(id);
        }catch (DataIntegrityViolationException e){
            throw new DataBaseException("não foi possível excluir o user com id" +id+" ela pode estar vinculada a outros registros");
        }
    }
}
