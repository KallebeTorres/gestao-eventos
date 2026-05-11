package com.skg.gestao_eventos.controller;

import com.skg.gestao_eventos.dto.request.RequisiçãoUserDTO;
import com.skg.gestao_eventos.dto.response.RetornoUserDTO;
import com.skg.gestao_eventos.dto.update.AtualizarUserDTO;
import com.skg.gestao_eventos.service.UserService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/users")
public class UserController {
    @Autowired
    private UserService userService;

    @PostMapping
    public ResponseEntity<RetornoUserDTO> salvarUser(@RequestBody @Valid RequisiçãoUserDTO requisiçãoUserDTO, UriComponentsBuilder uriBuilder){
        var user = userService.salvarUser(requisiçãoUserDTO);
        URI local = uriBuilder.path("/users/{id}").buildAndExpand(user.id()).toUri();
        return ResponseEntity.created(local).body(user);
    }
    @GetMapping
    public ResponseEntity<List<RetornoUserDTO>> retornoListaUsuario(){
        var user = userService.retornarListaUser();
        return ResponseEntity.ok(user);
    }
    @GetMapping("/{id}")
    public ResponseEntity<RetornoUserDTO> retornoUserId(@PathVariable Long id){
        var userId = userService.retornoUserId(id);
        return ResponseEntity.ok(userId);
    }
    @PutMapping("/me")
    public ResponseEntity<RetornoUserDTO> atualizarUsuarioLogado(@RequestBody AtualizarUserDTO dto){
        var user = userService.atualizarUsuarioLogado(dto);
        return ResponseEntity.ok(user);
    }
    @PutMapping("/{id}")
    public ResponseEntity<RetornoUserDTO> atualizarUser(@PathVariable Long id, @RequestBody @Valid AtualizarUserDTO atualizarUserDTO){
        var user = userService.atualizarUser(id, atualizarUserDTO);
        return ResponseEntity.ok(user);
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletarUsuarioDTO(@PathVariable Long id){
        userService.deletarUser(id);
        return ResponseEntity.noContent().build();
    }
}
