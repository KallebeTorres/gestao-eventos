package com.skg.gestao_eventos.service;

import com.skg.gestao_eventos.dto.request.RequisiçãoUserDTO;
import com.skg.gestao_eventos.dto.response.RetornoUserDTO;
import com.skg.gestao_eventos.dto.update.AtualizarUserDTO;
import com.skg.gestao_eventos.entity.User;
import com.skg.gestao_eventos.enums.RoleUser;
import com.skg.gestao_eventos.exceptions.BusinessException;
import com.skg.gestao_eventos.exceptions.DataBaseException;
import com.skg.gestao_eventos.exceptions.EntityNotFoundException;
import com.skg.gestao_eventos.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class UserService {
    @Autowired
    private UserRepository userRepository;
    @Autowired
    private PasswordEncoder passwordEncoder;

    @Transactional
    public void alterarRole(Long userId, RoleUser novaRole){
        var authentication = SecurityContextHolder.getContext().getAuthentication();
        if(authentication == null || !authentication.isAuthenticated()){
            throw new BusinessException("Usuário não autenticado");
        }
        User admin = (User) authentication.getPrincipal();

        if(!admin.getRole().equals(RoleUser.ADMIN)) {
            throw new BusinessException("Apenas ADMIN pode alterar roles");
        }
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new EntityNotFoundException("Usuário não encontrado"));
        user.setRole(novaRole);
    }

    @Transactional
    public RetornoUserDTO salvarUser(RequisiçãoUserDTO dto){
        User user = new User(dto);
        user.setSenha(passwordEncoder.encode(dto.senha()));
        userRepository.save(user);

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
    public RetornoUserDTO atualizarUser(Long id, AtualizarUserDTO dto){
        var user = userRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("user com id " + id + " não encontrado"));
        user.atualizarInformacoes(dto);
        if (dto.senha() != null) {
            user.setSenha(passwordEncoder.encode(dto.senha()));
        }
        return new RetornoUserDTO(user);
    }
    @Transactional
    public RetornoUserDTO atualizarUsuarioLogado(AtualizarUserDTO dto){
        var authentication = SecurityContextHolder.getContext().getAuthentication();
        if(authentication == null || !authentication.isAuthenticated()){
            throw new BusinessException("Usuário não autenticado");
        }
        User user = (User) authentication.getPrincipal();
        if (dto.email() != null && !dto.email().equals(user.getEmail())) {
            if (userRepository.findByEmail(dto.email()).isPresent()) {
                throw new BusinessException("Email já está em uso");
            }
        }
        user.atualizarInformacoes(dto);
        if (dto.senha() != null) {
            user.setSenha(passwordEncoder.encode(dto.senha()));
        }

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
