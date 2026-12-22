/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.eventoApp.controller;

import br.com.eventoApp.dto.ParticipanteCompletoDto;
import br.com.eventoApp.dto.ParticipanteDto;
import br.com.eventoApp.model.Participante;
import br.com.eventoApp.service.ParticipanteService;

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
@RequestMapping("/participantes")
@RequiredArgsConstructor
public class ParticipanteController {

    private final ParticipanteService participanteService;

    @PostMapping("/salvar")
    public ResponseEntity<Participante> salvar(@Valid @RequestBody Participante participante) {
        Participante novoObj = participanteService.salvar(participante);
        return new ResponseEntity<>(novoObj, HttpStatus.CREATED);
    }

    @PutMapping("/editar/{id}")
    public ResponseEntity<Participante> editar(@Valid @RequestBody Participante participante, @PathVariable Long id) {
        Participante novoObj = participanteService.editar(participante, id);
        return new ResponseEntity<>(novoObj, HttpStatus.OK);
    }

    @DeleteMapping("/excluir/{id}")
    public ResponseEntity<Void> excluir(@PathVariable Long id) {
        participanteService.excluir(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

    @GetMapping("/buscar_todos")
    public ResponseEntity<List<Participante>> buscarTodos() {
        List<Participante> lista = participanteService.buscarTodos();
        return new ResponseEntity<>(lista, HttpStatus.OK);
    }

    @GetMapping("/buscar_id/{id}")
    public ResponseEntity<ParticipanteDto> buscarId(@PathVariable Long id) {
        ParticipanteDto participante = participanteService.buscarIdDto(id);
        return ResponseEntity.ok(participante);
    }

    @GetMapping("/buscar_todos_dto")
    public ResponseEntity<List<ParticipanteDto>> buscarTodosDto() {
        List<ParticipanteDto> lista = participanteService.buscarTodosDto();
        return new ResponseEntity<>(lista, HttpStatus.OK);
    }

    @GetMapping("/buscar_todos_completo_dto")
    public ResponseEntity<List<ParticipanteCompletoDto>> buscarTodosCompletoDto() {
        List<ParticipanteCompletoDto> lista = participanteService.buscarTodosCompletoDto();
        return new ResponseEntity<>(lista, HttpStatus.OK);
    }

    @GetMapping("/buscar/{campo}/{valor}")
    public ResponseEntity<List<ParticipanteCompletoDto>> buscarPorCampo(@PathVariable String campo, @PathVariable String valor) {
        List<ParticipanteCompletoDto> lista = participanteService.buscarPorCampo(campo, valor);
        return new ResponseEntity<>(lista, HttpStatus.OK);
    }

    @GetMapping("/buscar_id_completo_dto/{id}")
    public ResponseEntity<ParticipanteCompletoDto> buscarIdCompletoDto(
            @PathVariable Long id) {
        ParticipanteCompletoDto participante
                = participanteService.buscarIdCompletoDto(id);
        return ResponseEntity.ok(participante);
    }
}
