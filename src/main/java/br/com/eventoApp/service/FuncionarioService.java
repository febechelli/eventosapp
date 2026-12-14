/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.eventoApp.service;

import br.com.eventoApp.model.Funcionario;
import br.com.eventoApp.repository.FuncionarioRepository;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

/**
 *
 * @author Felipe
 */
@Service
@RequiredArgsConstructor
public class FuncionarioService {

    private final FuncionarioRepository funcionarioRepo;

    public Funcionario salvar(Funcionario funcionario) {
        return funcionarioRepo.save(funcionario);
    }

    public Funcionario editar(Funcionario funcionario, Long id) {
        Funcionario obj = funcionarioRepo.findById(id).orElseThrow(() -> new RuntimeException("Funcionário não encontrado"));
        return obj;
    }

    public void excluir(Long id) {
        funcionarioRepo.deleteById(id);
    }

    public List<Funcionario> buscarTodos() {
        List<Funcionario> lista = funcionarioRepo.findAll();
        if (lista.isEmpty()) {
            throw new RuntimeException("Nenhuma funcionário cadastrado");
        }
        return lista;
    }

    public Funcionario buscarId(Long id) {
        Funcionario obj = funcionarioRepo.findById(id).orElseThrow(() -> new RuntimeException("Funcionário não encontrado"));
        return obj;
    }

}
