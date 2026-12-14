/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.eventoApp.service;


import br.com.eventoApp.model.Ingresso;
import br.com.eventoApp.repository.IngressoRepository;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

/**
 *
 * @author Felipe
 */
@Service
@RequiredArgsConstructor
public class IngressoService {
    
    
    private final IngressoRepository ingressoRepo;
    
     public Ingresso salvar(Ingresso ingresso) {
        return ingressoRepo.save(ingresso);
    }

    public Ingresso editar(Ingresso ingresso, Long id) {
        Ingresso obj = ingressoRepo.findById(id).orElseThrow(() -> new RuntimeException("Ingresso não encontrado"));
        return obj;
    }

    public void excluir(Long id) {
        ingressoRepo.deleteById(id);
    }

    public List<Ingresso> buscarTodos() {
        List<Ingresso> lista = ingressoRepo.findAll();
        if (lista.isEmpty()) {
            throw new RuntimeException("Nenhuma ingresso cadastrado");
        }
        return lista;
    }

    public Ingresso buscarId(Long id) {
        Ingresso obj = ingressoRepo.findById(id).orElseThrow(() -> new RuntimeException("Ingresso não encontrado"));
        return obj;
    }
}
