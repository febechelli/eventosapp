/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.eventoApp.service;

import br.com.eventoApp.dto.PatrocinadorCompletoDto;
import br.com.eventoApp.dto.PatrocinadorDto;
import br.com.eventoApp.model.Patrocinador;
import br.com.eventoApp.repository.PatrocinadorRepository;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

/**
 *
 * @author Felipe
 */
@Service
@RequiredArgsConstructor
public class PatrocinadorService {

    private final PatrocinadorRepository patrocinadorRepo;

    public Patrocinador salvar(Patrocinador patrocinador) {
        return patrocinadorRepo.save(patrocinador);
    }

    public Patrocinador editar(Patrocinador patrocinador, Long id) {
        Patrocinador obj = patrocinadorRepo.findById(id).orElseThrow(() -> new RuntimeException("Patrocinador não encontrado"));
        return obj;
    }

    public void excluir(Long id) {
        patrocinadorRepo.deleteById(id);
    }

    public List<Patrocinador> buscarTodos() {
        List<Patrocinador> lista = patrocinadorRepo.findAll();
        if (lista.isEmpty()) {
            throw new RuntimeException("Nenhuma patrocinador cadastrado");
        }
        return lista;
    }

    public Patrocinador buscarId(Long id) {
        Patrocinador obj = patrocinadorRepo.findById(id).orElseThrow(() -> new RuntimeException("Patrocinador não encontrado"));
        return obj;
    }

    public List<PatrocinadorDto> buscarTodosDto() {
        List<PatrocinadorDto> lista = patrocinadorRepo.buscarTodosDto();
        if (lista.isEmpty()) {
            throw new RuntimeException("Nenhum patrocinador cadastrado");
        }

        return lista;
    }

    public List<PatrocinadorCompletoDto> buscarTodosCompletoDto() {
        List<PatrocinadorCompletoDto> lista = patrocinadorRepo.buscarTodosCompletoDto();
        if (lista.isEmpty()) {
            throw new RuntimeException("Nenhum patrocinador cadastrado");
        }

        return lista;
    }

    public List<PatrocinadorCompletoDto> buscarPorCampo(String campo, String valor) {

        List<PatrocinadorCompletoDto> lista;

        switch (campo) {

            case "id" -> {
                lista = patrocinadorRepo.buscarPorId(Long.valueOf(valor));
            }

            case "cnpj" -> {
                lista = patrocinadorRepo.buscarPorCnpj(valor);
            }

            default -> {
                throw new RuntimeException("Campo de pesquisa inválido");
            }
        }

        if (lista.isEmpty()) {
            throw new RuntimeException("Nenhum patrocinador encontrado");
        }

        return lista;
    }
}
