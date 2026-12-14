/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.eventoApp.service;

import br.com.eventoApp.model.EventoPatrocinado;
import br.com.eventoApp.repository.EventoPatrocinadoRepository;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

/**
 *
 * @author Felipe
 */
@Service
@RequiredArgsConstructor
public class EventoPatrocinadoService {

    private final EventoPatrocinadoRepository epRepo;

    public EventoPatrocinado salvar(EventoPatrocinado eventoP) {
        return epRepo.save(eventoP);
    }

    public EventoPatrocinado editar(EventoPatrocinado eventoP, Long id) {
        EventoPatrocinado obj = epRepo.findById(id).orElseThrow(() -> new RuntimeException("Evento Patrocinado não encontrado"));
        return obj;
    }

    public void excluir(Long id) {
        epRepo.deleteById(id);
    }

    public List<EventoPatrocinado> buscarTodos() {
        List<EventoPatrocinado> lista = epRepo.findAll();
        if (lista.isEmpty()) {
            throw new RuntimeException("Nenhuma evento patrocinado cadastrado");
        }
        return lista;
    }

    public EventoPatrocinado buscarId(Long id) {
        EventoPatrocinado obj = epRepo.findById(id).orElseThrow(() -> new RuntimeException("Evento Patrocinado não encontrado"));
        return obj;
    }

}
