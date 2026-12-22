/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.eventoApp.controller;

import br.com.eventoApp.dto.PatrocinadorCompletoDto;
import br.com.eventoApp.dto.PatrocinadorDto;
import br.com.eventoApp.model.Patrocinador;
import br.com.eventoApp.service.PatrocinadorService;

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
@RequestMapping("/patrocinadores")
@RequiredArgsConstructor
public class PatrocinadorController {

    private final PatrocinadorService patrocinadorService;

    @PostMapping("/salvar")
    public ResponseEntity<Patrocinador> salvar(@Valid @RequestBody Patrocinador patrocinador) {
        Patrocinador novoObj = patrocinadorService.salvar(patrocinador);
        return new ResponseEntity<>(novoObj, HttpStatus.CREATED);
    }

    @PutMapping("/editar/{id}")
    public ResponseEntity<Patrocinador> editar(@Valid @RequestBody Patrocinador patrocinador, @PathVariable Long id) {
        Patrocinador novoObj = patrocinadorService.editar(patrocinador, id);
        return new ResponseEntity<>(novoObj, HttpStatus.OK);
    }

    @DeleteMapping("/excluir/{id}")
    public ResponseEntity<Void> excluir(@PathVariable Long id) {
        patrocinadorService.excluir(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

    @GetMapping("/buscar_todos")
    public ResponseEntity<List<Patrocinador>> buscarTodos() {
        List<Patrocinador> lista = patrocinadorService.buscarTodos();
        return new ResponseEntity<>(lista, HttpStatus.OK);
    }

    @GetMapping("/buscar_id/{id}")
    public ResponseEntity<Patrocinador> buscarId(@PathVariable Long id) {
        Patrocinador novoObj = patrocinadorService.buscarId(id);
        return new ResponseEntity<>(novoObj, HttpStatus.OK);
    }

    @GetMapping("/buscar_todos_dto")
    public ResponseEntity<List<PatrocinadorDto>> buscarTodosDto() {
        List<PatrocinadorDto> lista = patrocinadorService.buscarTodosDto();
        return new ResponseEntity<>(lista, HttpStatus.OK);
    }

    @GetMapping("/buscar_todos_completo_dto")
    public ResponseEntity<List<PatrocinadorCompletoDto>> buscarTodosCompletoDto() {
        List<PatrocinadorCompletoDto> lista = patrocinadorService.buscarTodosCompletoDto();
        return new ResponseEntity<>(lista, HttpStatus.OK);
    }
    
       @GetMapping("/buscar/{campo}/{valor}")
    public ResponseEntity<List<PatrocinadorCompletoDto>> buscarPorCampo(@PathVariable String campo, @PathVariable String valor) {
        List<PatrocinadorCompletoDto> lista = patrocinadorService.buscarPorCampo(campo, valor);
        return new ResponseEntity<>(lista, HttpStatus.OK);
    }
}
