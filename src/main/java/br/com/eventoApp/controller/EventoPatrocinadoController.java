/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.eventoApp.controller;

import br.com.eventoApp.dto.EventoPatrocinadoCompletoDto;
import br.com.eventoApp.model.EventoPatrocinado;
import br.com.eventoApp.service.EventoPatrocinadoService;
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
@RequestMapping("/eventos_patrocinadores")
@RequiredArgsConstructor
public class EventoPatrocinadoController {

    private final EventoPatrocinadoService eventoPService;

    @PostMapping("/salvar")
    public ResponseEntity<EventoPatrocinado> salvar(@Valid @RequestBody EventoPatrocinadoCompletoDto eventoPatrocinado) {
        EventoPatrocinado novoObj = eventoPService.salvar(eventoPatrocinado);
        return new ResponseEntity<>(novoObj, HttpStatus.CREATED);
    }

    @PutMapping("/editar/{id}")
    public ResponseEntity<EventoPatrocinado> editar(@Valid @RequestBody EventoPatrocinado eventoPatrocinado, @PathVariable Long id) {
        EventoPatrocinado novoObj = eventoPService.editar(eventoPatrocinado, id);
        return new ResponseEntity<>(novoObj, HttpStatus.OK);
    }

    @DeleteMapping("/excluir/{id}")
    public ResponseEntity<Void> excluir(@PathVariable Long id) {
        eventoPService.excluir(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

    @GetMapping("/buscar_todos")
    public ResponseEntity<List<EventoPatrocinado>> buscarTodos() {
        List<EventoPatrocinado> lista = eventoPService.buscarTodos();
        return new ResponseEntity<>(lista, HttpStatus.OK);
    }

    @GetMapping("/buscar_id/{id}")
    public ResponseEntity<EventoPatrocinado> buscarId(@PathVariable Long id) {
        EventoPatrocinado novoObj = eventoPService.buscarId(id);
        return new ResponseEntity<>(novoObj, HttpStatus.OK);
    }

    @GetMapping("/buscar_todos_completo_dto")
    public ResponseEntity<List<EventoPatrocinadoCompletoDto>> buscarTodosCompeltoDto() {
        List<EventoPatrocinadoCompletoDto> lista = eventoPService.buscarTodosCompletoDto();
        return new ResponseEntity<>(lista, HttpStatus.OK);
    }
}
