package com.skg.gestao_eventos.controller;

import com.skg.gestao_eventos.dto.request.RequisiçãoInscricaoDTO;
import com.skg.gestao_eventos.dto.response.RetornoInscricaoDTO;
import com.skg.gestao_eventos.service.InscricaoService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/inscricoes")
public class InscricaoController {
    @Autowired
    private InscricaoService inscricaoService;

    @PostMapping
    public ResponseEntity<RetornoInscricaoDTO> realizarInscricao(@RequestBody @Valid RequisiçãoInscricaoDTO requisiçãoInscricaoDTO, UriComponentsBuilder uriBuilder){
        var inscricao = inscricaoService.realizarInscricao(requisiçãoInscricaoDTO);
        URI local = uriBuilder.path("/inscricoes/{id}").buildAndExpand(inscricao.id()).toUri();
        return ResponseEntity.created(local).body(inscricao);
    }
    @GetMapping
    public ResponseEntity<List<RetornoInscricaoDTO>> retornoListaInscricao(){
        var inscricao = inscricaoService.retornarListaInscricao();
        return ResponseEntity.ok(inscricao);
    }
    @GetMapping("/{id}")
    public ResponseEntity<RetornoInscricaoDTO> retornoInscricaoId(@PathVariable Long id){
        var inscricaoId = inscricaoService.retornoInscricaoId(id);
        return ResponseEntity.ok(inscricaoId);
    }
    @GetMapping("/minhas")
    public ResponseEntity<List<RetornoInscricaoDTO>> minhasInscricoes(){
        return ResponseEntity.ok(inscricaoService.minhasInscricoes());
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> cancelarIncricao(@PathVariable Long id){
        inscricaoService.cancelarInscricao(id);
        return ResponseEntity.noContent().build();
    }
    @PatchMapping("/{id}/check-in")
    public ResponseEntity<String> realizarCheckIn(@PathVariable Long id){
        String checkinConfirmado = inscricaoService.realizarCheckIn(id);

        return ResponseEntity.ok(checkinConfirmado);
    }
}
