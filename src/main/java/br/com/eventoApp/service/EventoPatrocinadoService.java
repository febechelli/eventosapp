/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.eventoApp.service;

import br.com.eventoApp.dto.EventoPatrocinadoCompletoDto;
import br.com.eventoApp.model.Evento;
import br.com.eventoApp.model.EventoPatrocinado;
import br.com.eventoApp.model.Patrocinador;
import br.com.eventoApp.repository.EventoPatrocinadoRepository;
import br.com.eventoApp.repository.EventoRepository;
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
public class EventoPatrocinadoService {

    private final EventoPatrocinadoRepository epRepo;
    private final EventoRepository eventoRepo;
    private final PatrocinadorRepository patrocinadorRepo;

    public EventoPatrocinado salvar(EventoPatrocinadoCompletoDto eventoP) {

        EventoPatrocinado novoObj = new EventoPatrocinado();

        Long evento_id = eventoP.getEvento_id();
        String patrocinador_cnpj = eventoP.getPatrocinador_cnpj();

        Evento evento = eventoRepo.findById(evento_id)
                .orElseThrow(() -> new RuntimeException("Evento não encontrado"));

        Patrocinador patrocinador = patrocinadorRepo.findByCnpj(patrocinador_cnpj)
                .orElseThrow(() -> new RuntimeException("Patrocinador não encontrado"));

        novoObj.setEvento(evento);
        novoObj.setPatrocinador(patrocinador);
        novoObj.setValor(eventoP.getValor());

        return epRepo.save(novoObj);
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

    public List<EventoPatrocinadoCompletoDto> buscarTodosCompletoDto() {
        List<EventoPatrocinadoCompletoDto> lista = epRepo.buscarTodosCompletoDto();
        if (lista.isEmpty()) {
            throw new RuntimeException("Nenhuma evento patrocinado cadastrado");
        }
        return lista;
    }

}
