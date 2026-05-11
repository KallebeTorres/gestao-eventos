package com.skg.gestao_eventos.service;

import com.skg.gestao_eventos.dto.request.RequisiçãoInscricaoDTO;
import com.skg.gestao_eventos.dto.response.RetornoInscricaoDTO;
import com.skg.gestao_eventos.entity.Evento;
import com.skg.gestao_eventos.entity.Inscricao;
import com.skg.gestao_eventos.entity.User;
import com.skg.gestao_eventos.enums.RoleUser;
import com.skg.gestao_eventos.enums.StatusEvento;
import com.skg.gestao_eventos.enums.StatusInscricao;
import com.skg.gestao_eventos.enums.StatusPresenca;
import com.skg.gestao_eventos.exceptions.BusinessException;
import com.skg.gestao_eventos.exceptions.DataBaseException;
import com.skg.gestao_eventos.exceptions.EntityNotFoundException;
import com.skg.gestao_eventos.repository.EventoRepository;
import com.skg.gestao_eventos.repository.InscricaoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class InscricaoService {
    @Autowired
    private InscricaoRepository inscricaoRepository;
    @Autowired
    private EventoRepository eventoRepository;


//    @Transactional
//    public RetornoInscricaoDTO salvarInscricao(RequisiçãoInscricaoDTO requisiçãoInscricaoDTO){
//        var inscricao = inscricaoRepository.save(new Inscricao(requisiçãoInscricaoDTO));
//        return new RetornoInscricaoDTO(inscricao);
//    }
    @Transactional
    public RetornoInscricaoDTO realizarInscricao(RequisiçãoInscricaoDTO requisiçãoInscricaoDTO){

        var authentication = SecurityContextHolder.getContext().getAuthentication();
        if(authentication == null || !authentication.isAuthenticated()){
            throw new BusinessException("Usuário não autenticado");
        }
        User user = (User) authentication.getPrincipal();

        var inscricao = new Inscricao();
        var evento = eventoRepository.findById(requisiçãoInscricaoDTO.eventoId())
                .orElseThrow(() -> new EntityNotFoundException("evento não encontrado"));

        validarPeriodoEvento(evento);

        if (inscricaoRepository.existsByUserIdAndEventoId(
                user.getId(),
                requisiçãoInscricaoDTO.eventoId())) {
            throw new BusinessException("usuário já inscrito no evento");
        }

        if (evento.getVagasDisponiveis()>0){
            inscricao.setStatus(StatusInscricao.CONFIRMADA);
            evento.setVagasDisponiveis(evento.getVagasDisponiveis() - 1);
        }else{
            inscricao.setStatus(StatusInscricao.LISTA_ESPERA);
        }

        inscricao.setEvento(evento);
        inscricao.setUser(user);
        inscricao.setDataInscricao(LocalDateTime.now());
        inscricaoRepository.save(inscricao);
        return new RetornoInscricaoDTO(inscricao);
    }

    @Transactional
    public void cancelarInscricao(Long id){

        var inscricao = inscricaoRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Inscrição não encontrada"));
        var evento = inscricao.getEvento();

        var authentication = SecurityContextHolder.getContext().getAuthentication();
        if(authentication == null || !authentication.isAuthenticated()){
            throw new BusinessException("Usuário não autenticado");
        }
        User user = (User) authentication.getPrincipal();

        if (!inscricao.getUser().getId().equals(user.getId()) &&
                !user.getRole().equals(RoleUser.ADMIN)) {
            throw new BusinessException("Você não pode cancelar essa inscrição");
        }

        validarPeriodoEvento(evento);

        if (inscricao.getStatus() == StatusInscricao.CANCELADA){
            throw new BusinessException("inscricao já foi cancelada");
        }

        if (inscricao.getStatus() == StatusInscricao.CONFIRMADA) {
            if (evento.getVagasDisponiveis() < evento.getVagasTotais()) {
                evento.setVagasDisponiveis(evento.getVagasDisponiveis() + 1);
            }

            var proximo = inscricaoRepository
                    .findFirstByEventoIdAndStatusOrderByDataInscricaoAsc(
                            evento.getId(),
                            StatusInscricao.LISTA_ESPERA
                    );

            if (proximo.isPresent()) {
                var inscricaoPromovida = proximo.get();
                inscricaoPromovida.setStatus(StatusInscricao.CONFIRMADA);
                evento.setVagasDisponiveis(evento.getVagasDisponiveis() - 1);
            }
        }
        inscricao.setStatus(StatusInscricao.CANCELADA);
    }

    @Transactional(readOnly = true)
    public List<RetornoInscricaoDTO> retornarListaInscricao(){
        var listaInscricao = inscricaoRepository.findAll().stream().map(RetornoInscricaoDTO::new).toList();
        return listaInscricao;
    }
    @Transactional(readOnly = true)
    public List<RetornoInscricaoDTO> minhasInscricoes(){
        var authentication = SecurityContextHolder.getContext().getAuthentication();
        User user = (User) authentication.getPrincipal();

        return inscricaoRepository.findAll().stream()
                .filter(i -> i.getUser().getId().equals(user.getId()))
                .map(RetornoInscricaoDTO::new)
                .toList();
    }
    @Transactional
    public String realizarCheckIn(Long inscricaoId) {
        Inscricao inscricao = inscricaoRepository.findById(inscricaoId)
                .orElseThrow(() ->
                        new EntityNotFoundException("Inscrição não encontrada"));

        var authentication = SecurityContextHolder.getContext().getAuthentication();
        if (authentication == null || !authentication.isAuthenticated()) {
            throw new BusinessException("Usuário não autenticado");
        }
        User userLogado = (User) authentication.getPrincipal();
        if (!inscricao.getUser().getId().equals(userLogado.getId())) {
            throw new BusinessException("Você não pode realizar check-in em inscrição de outro usuário");
        }
        if (inscricao.getEvento().getStatusEvento() != StatusEvento.EM_ANDAMENTO) {
            throw new BusinessException("O evento não está em andamento");
        }
        if (inscricao.getStatus() != StatusInscricao.CONFIRMADA) {
            throw new BusinessException("A inscrição não está confirmada");
        }
        if (inscricao.getStatusPresenca() == StatusPresenca.PRESENTE) {
            throw new BusinessException("Check-in já realizado");
        }
        inscricao.setCheckInRealizado(true);
        String checkinconfirmado = "Checkin Confirmado";
        inscricao.setStatusPresenca(StatusPresenca.PRESENTE);
        return checkinconfirmado;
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
    private void validarPeriodoEvento(Evento evento) {
        LocalDateTime agora = LocalDateTime.now();

        if (agora.isBefore(evento.getDataAberturaInscricao())){
            throw new BusinessException("inscrições para o evento ainda não começaram");
        }

        if (agora.isAfter(evento.getDataFim())){
            throw new BusinessException("o evento já terminou");
        }

        if (agora.isAfter(evento.getDataInicio())){
            throw new BusinessException("o evento já começou");
        }
    }
}

