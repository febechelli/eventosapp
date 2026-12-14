/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.eventoApp.service;

import br.com.eventoApp.model.Equipe;
import br.com.eventoApp.repository.EquipeRepository;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

/**
 *
 * @author Felipe
 */
@Service
@RequiredArgsConstructor
public class EquipeService {

    private final EquipeRepository equipeRepo;

    public Equipe salvar(Equipe equipe) {
        return equipeRepo.save(equipe);
    }

    public Equipe editar(Equipe equipe, Long id) {
        Equipe obj = equipeRepo.findById(id).orElseThrow(() -> new RuntimeException("Equipe não encontrado"));
        return obj;
    }

    public void excluir(Long id) {
        equipeRepo.deleteById(id);
    }

    public List<Equipe> buscarTodos() {
        List<Equipe> lista = equipeRepo.findAll();
        if (lista.isEmpty()) {
            throw new RuntimeException("Nenhuma equipe cadastrada");
        }
        return lista;
    }

    public Equipe buscarId(Long id) {
        Equipe obj = equipeRepo.findById(id).orElseThrow(() -> new RuntimeException("Equipe não encontrado"));
        return obj;
    }

}
