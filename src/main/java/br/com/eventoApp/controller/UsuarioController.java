/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.eventoApp.controller;

import br.com.eventoApp.dto.UsuarioLoginDto;
import br.com.eventoApp.model.Usuario;
import br.com.eventoApp.service.UsuarioService;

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
@RequestMapping("/usuarios")
@RequiredArgsConstructor
public class UsuarioController {

    private final UsuarioService usuarioService;

    @PostMapping("/salvar")
    public ResponseEntity<Usuario> salvar(@Valid @RequestBody Usuario usuario) {
        Usuario novoObj = usuarioService.salvar(usuario);
        return new ResponseEntity<>(novoObj, HttpStatus.CREATED);
    }

    @PutMapping("/editar/{id}")
    public ResponseEntity<Usuario> editar(@Valid @RequestBody Usuario usuario, @PathVariable Long id) {
        Usuario novoObj = usuarioService.editar(usuario, id);
        return new ResponseEntity<>(novoObj, HttpStatus.OK);
    }

    @DeleteMapping("/excluir/{id}")
    public ResponseEntity<Void> excluir(@PathVariable Long id) {
        usuarioService.excluir(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

    @GetMapping("/buscar_todos")
    public ResponseEntity<List<Usuario>> buscarTodos() {
        List<Usuario> lista = usuarioService.buscarTodos();
        return new ResponseEntity<>(lista, HttpStatus.OK);
    }

    @GetMapping("/buscar_id/{id}")
    public ResponseEntity<Usuario> buscarId(@PathVariable Long id) {
        Usuario novoObj = usuarioService.buscarId(id);
        return new ResponseEntity<>(novoObj, HttpStatus.OK);
    }

    @GetMapping("/buscar/{campo}/{valor}")
    public ResponseEntity<List<Usuario>> buscarTodos(@PathVariable String campo, @PathVariable String valor) {
        List<Usuario> lista = usuarioService.buscarPorCampo(campo, valor);
        return new ResponseEntity<>(lista, HttpStatus.OK);
    }

    @PostMapping("/login")
    public ResponseEntity<UsuarioLoginDto> login(@RequestBody Usuario usuario) {

        Usuario usuarioLogado = usuarioService.login(
                usuario.getEmail(),
                usuario.getSenha()
        );

        UsuarioLoginDto dados = new UsuarioLoginDto(
                usuarioLogado.getId(),
                usuarioLogado.getEmail(),
                usuarioLogado.getTipo()
        );

        return new ResponseEntity<>(dados, HttpStatus.OK);
    }

}
