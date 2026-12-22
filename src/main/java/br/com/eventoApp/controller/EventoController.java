/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.eventoApp.controller;

import br.com.eventoApp.dto.EventoCompletoDto;
import br.com.eventoApp.dto.EventoDto;
import br.com.eventoApp.model.Evento;
import br.com.eventoApp.service.EventoService;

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
@RequestMapping("/eventos")
@RequiredArgsConstructor
public class EventoController {

    private final EventoService eventoService;

    @PostMapping("/salvar")
    public ResponseEntity<Evento> salvar(@Valid @RequestBody Evento evento) {
        Evento novoObj = eventoService.salvar(evento);
        return new ResponseEntity<>(novoObj, HttpStatus.CREATED);
    }

    @PutMapping("/editar/{id}")
    public ResponseEntity<Void> editar(
            @Valid @RequestBody Evento evento,
            @PathVariable Long id) {

        eventoService.editar(evento, id);

        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/excluir/{id}")
    public ResponseEntity<Void> exlcuir(@PathVariable Long id) {
        eventoService.excluir(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

    @GetMapping("/buscar_todos")
    public ResponseEntity<List<Evento>> buscarTodos() {
        List<Evento> lista = eventoService.buscarTodos();
        return new ResponseEntity<>(lista, HttpStatus.OK);
    }

    @GetMapping("/buscar_id/{id}")
    public ResponseEntity<EventoDto> buscarId(@PathVariable Long id) {
        Evento evento = eventoService.buscarId(id);

        EventoDto dto = new EventoDto(
                evento.getId(),
                evento.getNome()
        );

        return ResponseEntity.ok(dto);
    }

    @GetMapping("/buscar_todos_dto")
    public ResponseEntity<List<EventoDto>> buscarTodosDto() {
        List<EventoDto> lista = eventoService.buscarTodosDto();
        return new ResponseEntity<>(lista, HttpStatus.OK);
    }

    @GetMapping("/buscar_todos_completo_dto")
    public ResponseEntity<List<EventoCompletoDto>> buscarTodosCompletoDto() {
        List<EventoCompletoDto> lista = eventoService.buscarTodosCompletoDto();
        return new ResponseEntity<>(lista, HttpStatus.OK);
    }

    @GetMapping("/buscar_id_completo_dto/{id}")
    public ResponseEntity<EventoCompletoDto> buscarIdCompletoDto(
            @PathVariable Long id) {

        EventoCompletoDto evento = eventoService.buscarIdCompletoDto(id);

        return ResponseEntity.ok(evento);
    }

    @GetMapping("/buscar/{campo}/{valor}")
    public ResponseEntity<List<EventoCompletoDto>> buscarPorCampo(@PathVariable String campo, @PathVariable String valor) {
        List<EventoCompletoDto> lista = eventoService.buscarPorCampo(campo, valor);
        return new ResponseEntity<>(lista, HttpStatus.OK);
    }
}
