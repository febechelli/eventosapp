/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.eventoApp.controller;

import br.com.eventoApp.dto.EquipeCompletoDto;
import br.com.eventoApp.dto.EquipeDto;
import br.com.eventoApp.model.Equipe;
import br.com.eventoApp.service.EquipeService;
import jakarta.validation.Valid;
import java.util.List;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 *
 * @author Felipe
 */
@RestController
@RequestMapping("/equipes")
@RequiredArgsConstructor

public class EquipeController {

    private final EquipeService equipeService;

    @PostMapping("/salvar")
    public ResponseEntity<Equipe> salvar(@Valid @RequestBody EquipeDto equipe) {
        Equipe novoObj = equipeService.salvar(equipe);
        return new ResponseEntity<>(novoObj, HttpStatus.CREATED);
    }

    @PutMapping("/editar/{id}")
    public ResponseEntity<Equipe> editar(@Valid @RequestBody Equipe equipe, @PathVariable Long id) {
        Equipe novoObj = equipeService.editar(equipe, id);
        return new ResponseEntity<>(novoObj, HttpStatus.OK);
    }

    @DeleteMapping("/excluir/{id}")
    public ResponseEntity<Void> excluir(@PathVariable Long id) {
        equipeService.excluir(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

    @GetMapping("/buscar_todos")
    public ResponseEntity<List<Equipe>> buscarTodos() {
        List<Equipe> lista = equipeService.buscarTodos();
        return new ResponseEntity<>(lista, HttpStatus.OK);
    }

    @GetMapping("/buscar_id/{id}")
    public ResponseEntity<Equipe> buscarId(Long id) {
        Equipe novoObj = equipeService.buscarId(id);
        return new ResponseEntity<>(novoObj, HttpStatus.OK);
    }

    @GetMapping("/buscar_todos_completo_dto")
    public ResponseEntity<List<EquipeCompletoDto>> buscarTodosCompletoDto() {
        List<EquipeCompletoDto> lista = equipeService.buscarTodosCompletoDto();
        return new ResponseEntity<>(lista, HttpStatus.OK);
    }

    @GetMapping("/buscar_todos_dto")
    public ResponseEntity<List<EquipeDto>> buscarTodosDto() {
        List<EquipeDto> lista = equipeService.buscarTodosDto();
        return new ResponseEntity<>(lista, HttpStatus.OK);
    }
}
