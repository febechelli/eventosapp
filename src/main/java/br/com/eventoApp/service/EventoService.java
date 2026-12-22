/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.eventoApp.service;

import br.com.eventoApp.dto.EventoCompletoDto;
import br.com.eventoApp.dto.EventoDto;
import br.com.eventoApp.model.Evento;
import br.com.eventoApp.repository.EventoRepository;
import jakarta.transaction.Transactional;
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

    @Transactional
    public Evento editar(Evento evento, Long id) {

        Evento obj = eventoRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Evento não encontrado"));

        obj.setCapacidade(evento.getCapacidade());
        obj.setData(evento.getData());
        obj.setDescricao(evento.getDescricao());
        obj.setLocal(evento.getLocal());
        obj.setNome(evento.getNome());

        return eventoRepo.save(obj);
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

    public List<EventoCompletoDto> buscarTodosCompletoDto() {
        List<EventoCompletoDto> lista = eventoRepo.buscarTodosCompletoDto();

        if (lista.isEmpty()) {
            throw new RuntimeException("Nenhum evento cadastrado");
        }

        return lista;
    }

    public List<EventoDto> buscarTodosDto() {
        List<EventoDto> lista = eventoRepo.buscarTodosDto();

        if (lista.isEmpty()) {
            throw new RuntimeException("Nenhum evento cadastrado");
        }

        return lista;
    }

    public List<EventoCompletoDto> buscarPorCampo(String campo, String valor) {

        List<EventoCompletoDto> lista;

        switch (campo) {

            case "id" -> {
                lista = eventoRepo.buscarPorId(Long.valueOf(valor));
            }

            case "local" -> {
                lista = eventoRepo.buscarPorLocal(valor);
            }

            default -> {
                throw new RuntimeException("Campo de pesquisa inválido");
            }
        }

        if (lista.isEmpty()) {
            throw new RuntimeException("Nenhum evento encontrado");
        }

        return lista;
    }
    
    public EventoCompletoDto buscarIdCompletoDto(Long id) {

    return eventoRepo.buscarIdCompletoDto(id)
            .orElseThrow(() -> new RuntimeException("Evento não encontrado"));
}

}
