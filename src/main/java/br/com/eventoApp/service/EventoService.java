/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.eventoApp.service;

import br.com.eventoApp.model.Evento;
import br.com.eventoApp.repository.EventoRepository;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

/**
 *
 * @author Felipe
 */
@Service
@RequiredArgsConstructor
public class EventoService {
    

    private final EventoRepository eventoRepo;
    
        public Evento salvar(Evento evento) {
        return eventoRepo.save(evento);
    }

    public Evento editar(Evento evento, Long id) {
        Evento obj = eventoRepo.findById(id).orElseThrow(() -> new RuntimeException("Evento não encontrado"));
        return obj;
    }

    public void excluir(Long id) {
        eventoRepo.deleteById(id);
    }

    public List<Evento> buscarTodos() {
        List<Evento> lista = eventoRepo.findAll();
        if (lista.isEmpty()) {
            throw new RuntimeException("Nenhuma evento cadastrado");
        }
        return lista;
    }

    public Evento buscarId(Long id) {
        Evento obj = eventoRepo.findById(id).orElseThrow(() -> new RuntimeException("Evento não encontrado"));
        return obj;
    }
    
}
