/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.eventoApp.controller;

import br.com.eventoApp.dto.FuncionarioCompletoDto;
import br.com.eventoApp.dto.FuncionarioDto;
import br.com.eventoApp.model.Funcionario;
import br.com.eventoApp.service.FuncionarioService;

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
@RequestMapping("/funcionarios")
@RequiredArgsConstructor
public class FuncionarioController {

    private final FuncionarioService funcionarioService;

    @PostMapping("/salvar")
    public ResponseEntity<Funcionario> salvar(@Valid @RequestBody FuncionarioDto funcionario) {
        Funcionario novoObj = funcionarioService.salvar(funcionario);
        return new ResponseEntity<>(novoObj, HttpStatus.CREATED);
    }

    @PutMapping("/editar/{id}")
    public ResponseEntity<Funcionario> editar(@Valid @RequestBody Funcionario funcionario, @PathVariable Long id) {
        Funcionario novoObj = funcionarioService.editar(funcionario, id);
        return new ResponseEntity<>(novoObj, HttpStatus.OK);
    }

    @DeleteMapping("/excluir/{id}")
    public ResponseEntity<Void> excluir(@PathVariable Long id) {
        funcionarioService.excluir(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

    @GetMapping("/buscar_todos")
    public ResponseEntity<List<Funcionario>> busscarTodos() {
        List<Funcionario> lista = funcionarioService.buscarTodos();
        return new ResponseEntity<>(lista, HttpStatus.OK);
    }

    @GetMapping("/buscar_id/{id}")
    public ResponseEntity<FuncionarioDto> buscarId(@PathVariable Long id) {

        FuncionarioDto funcionario = funcionarioService.buscarIdDto(id);

        return ResponseEntity.ok(funcionario);
    }

    @GetMapping("/buscar_todos_dto")
    public ResponseEntity<List<FuncionarioDto>> buscarTodosDto() {
        List<FuncionarioDto> lista = funcionarioService.buscarTodosDto();
        return new ResponseEntity<>(lista, HttpStatus.OK);
    }

    @GetMapping("/buscar_todos_completo_dto")
    public ResponseEntity<List<FuncionarioCompletoDto>> buscarTodosCompletoDto() {
        List<FuncionarioCompletoDto> lista = funcionarioService.buscarTodosCompletoDto();
        return new ResponseEntity<>(lista, HttpStatus.OK);
    }

    @GetMapping("/buscar/{campo}/{valor}")
    public ResponseEntity<List<FuncionarioCompletoDto>> buscarTodosCompletoDto(@PathVariable String campo, @PathVariable String valor) {
        List<FuncionarioCompletoDto> lista = funcionarioService.buscarPorCampo(campo, valor);
        return new ResponseEntity<>(lista, HttpStatus.OK);
    }

    @GetMapping("/buscar_id_completo_dto/{id}")
    public ResponseEntity<FuncionarioCompletoDto> buscarIdCompletoDto(
            @PathVariable Long id) {

        FuncionarioCompletoDto funcionario
                = funcionarioService.buscarIdCompletoDto(id);

        return ResponseEntity.ok(funcionario);
    }

}
