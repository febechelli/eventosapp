/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.eventoApp.service;

import br.com.eventoApp.model.Usuario;
import br.com.eventoApp.repository.UsuarioRepository;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

/**
 *
 * @author Felipe
 */
@Service
@RequiredArgsConstructor
public class UsuarioService {

    private final UsuarioRepository usuarioRepo;

    public Usuario salvar(Usuario usuario) {
        return usuarioRepo.save(usuario);
    }

    public Usuario editar(Usuario patrocinador, Long id) {
        Usuario obj = usuarioRepo.findById(id).orElseThrow(() -> new RuntimeException("Usuário não encontrado"));
        return obj;
    }

    public void excluir(Long id) {
        usuarioRepo.deleteById(id);
    }

    public List<Usuario> buscarTodos() {
        List<Usuario> lista = usuarioRepo.findAll();
        if (lista.isEmpty()) {
            throw new RuntimeException("Nenhuma usuario cadastrado");
        }
        return lista;
    }

    public Usuario buscarId(Long id) {
        Usuario obj = usuarioRepo.findById(id).orElseThrow(() -> new RuntimeException("Usuário não encontrado"));
        return obj;
    }

    public List<Usuario> buscarPorCampo(String campo, String valor) {

        List<Usuario> lista;

        switch (campo) {

            case "id" -> {
                lista = usuarioRepo.buscarPorId(Long.valueOf(valor));
            }

            case "email" -> {
                lista = usuarioRepo.buscarPorEmail(valor);
            }

            default -> {
                throw new RuntimeException("Campo de pesquisa inválido");
            }
        }

        if (lista.isEmpty()) {
            throw new RuntimeException("Nenhum usuário encontrado");
        }

        return lista;
    }

    public Usuario login(String email, String senha) {

    Usuario usuario = usuarioRepo.findByEmail(email)
            .orElseThrow(() -> new RuntimeException("Usuário não encontrado."));

    if (!usuario.getSenha().equals(senha)) {
        throw new RuntimeException("Senha incorreta.");
    }

    return usuario;
}
}
