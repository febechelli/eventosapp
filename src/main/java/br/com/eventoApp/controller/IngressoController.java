/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.eventoApp.controller;

import br.com.eventoApp.dto.IngressoCompletoDto;
import br.com.eventoApp.dto.IngressoDto;
import br.com.eventoApp.model.Ingresso;
import br.com.eventoApp.service.IngressoService;

import jakarta.validation.Valid;
import java.util.List;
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
@RequestMapping("/ingressos")
@RequiredArgsConstructor
public class IngressoController {

    private final IngressoService ingressoService;

    @PostMapping("/salvar")
    public ResponseEntity<Ingresso> salvar(@Valid @RequestBody IngressoDto ingresso) {
        Ingresso novoObj = ingressoService.salvar(ingresso);
        return new ResponseEntity<>(novoObj, HttpStatus.CREATED);
    }

    @PutMapping("/editar/{id}")
    public ResponseEntity<Ingresso> editar(@Valid @RequestBody IngressoCompletoDto ingresso, @PathVariable Long id) {
        Ingresso novoObj = ingressoService.editar(ingresso, id);
        return new ResponseEntity<>(novoObj, HttpStatus.OK);
    }

    @DeleteMapping("/excluir/{id}")
    public ResponseEntity<Void> excluir(@PathVariable Long id) {
        ingressoService.excluir(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

    @GetMapping("/buscar_todos")
    public ResponseEntity<List<Ingresso>> buscarTodos() {
        List<Ingresso> lista = ingressoService.buscarTodos();
        return new ResponseEntity<>(lista, HttpStatus.OK);
    }

    @GetMapping("/buscar_id/{id}")
    public ResponseEntity<Ingresso> buscarId(@PathVariable Long id) {
        Ingresso novoObj = ingressoService.buscarId(id);
        return new ResponseEntity<>(novoObj, HttpStatus.OK);
    }

    @GetMapping("/buscar_todos_dto")
    public ResponseEntity<List<IngressoDto>> buscarTodosDto() {
        List<IngressoDto> lista = ingressoService.buscarTodosDto();
        return new ResponseEntity<>(lista, HttpStatus.OK);
    }

    @GetMapping("/buscar_todos_completo_dto")
    public ResponseEntity<List<IngressoCompletoDto>> buscarTodosCompletoDto() {
        List<IngressoCompletoDto> lista = ingressoService.buscarTodosCompletoDto();
        return new ResponseEntity<>(lista, HttpStatus.OK);
    }
    
      @GetMapping("/buscar/{campo}/{valor}")
    public ResponseEntity<List<IngressoCompletoDto>> buscarPorCampo(@PathVariable String campo, @PathVariable String valor) {
        List<IngressoCompletoDto> lista = ingressoService.buscarPorCampo(campo, valor);
        return new ResponseEntity<>(lista, HttpStatus.OK);
    }
}
