package com.skg.gestao_eventos.controller;

import com.skg.gestao_eventos.dto.request.RequisiçãoEventoDTO;
import com.skg.gestao_eventos.dto.response.RetornoEventoDTO;
import com.skg.gestao_eventos.dto.response.RetornoStatusEventosDTO;
import com.skg.gestao_eventos.dto.update.AtualizarEventoDTO;
import com.skg.gestao_eventos.entity.Evento;
import com.skg.gestao_eventos.service.EventoService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/eventos")
public class EventoController {
    @Autowired
    private EventoService eventoService;


    @PostMapping
    public ResponseEntity<RetornoEventoDTO> salvarEvento(@RequestBody @Valid RequisiçãoEventoDTO requisiçãoEventoDTO, UriComponentsBuilder uriBuilder){
        var evento = eventoService.salvarEvento(requisiçãoEventoDTO);
        URI local = uriBuilder.path("/eventos/{id}").buildAndExpand(evento.id()).toUri();
        return ResponseEntity.created(local).body(evento);
    }
    @GetMapping
    public ResponseEntity<List<RetornoEventoDTO>> retornoListaUsuario(){
        var evento = eventoService.retornarListaEvento();
        return ResponseEntity.ok(evento);
    }
    @GetMapping("/abertos")
    public List<RetornoStatusEventosDTO> listarAbertos(){
        return eventoService.listarEventosAbertos();
    }
    @GetMapping("/andamentos")
    public List<RetornoStatusEventosDTO> listarEmAndamentos(){
        return eventoService.listarEventosEmAndamentos();
    }
    @GetMapping("/encerrados")
    public List<RetornoStatusEventosDTO> listarEncerrados(){
        return eventoService.listarEventosEncerrados();
    }
    @GetMapping("/{id}")
    public ResponseEntity<RetornoEventoDTO> retornoEventoId(@PathVariable Long id){
        var eventoId = eventoService.retornoEventoId(id);
        return ResponseEntity.ok(eventoId);
    }
    @PutMapping("/{id}")
    public ResponseEntity<RetornoEventoDTO> atualizarEvento(@PathVariable Long id, @RequestBody @Valid AtualizarEventoDTO atualizarEventoDTO){
        var evento = eventoService.atualizarEvento(id, atualizarEventoDTO);
        return ResponseEntity.ok(evento);
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletarUsuarioDTO(@PathVariable Long id){
        eventoService.deletarEvento(id);
        return ResponseEntity.noContent().build();
    }
}
