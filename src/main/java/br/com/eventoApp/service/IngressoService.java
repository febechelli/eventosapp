/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.eventoApp.service;

import br.com.eventoApp.dto.IngressoCompletoDto;
import br.com.eventoApp.dto.IngressoDto;
import br.com.eventoApp.model.Evento;
import br.com.eventoApp.model.Ingresso;
import br.com.eventoApp.model.Participante;
import br.com.eventoApp.repository.EventoRepository;
import br.com.eventoApp.repository.IngressoRepository;
import br.com.eventoApp.repository.ParticipanteRepository;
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
    private final ParticipanteRepository participanteRepo;
    private final EventoRepository eventoRepo;

    public Ingresso salvar(IngressoDto ingresso) {
        Ingresso novoIngresso = new Ingresso();

        novoIngresso.setTipo(ingresso.getTipo());
        novoIngresso.setValor(ingresso.getValor());
        novoIngresso.setDisponibilidade(ingresso.getDisponibilidade());
        novoIngresso.setNumero(ingresso.getNumero());
        
        Participante participante = participanteRepo.findById(ingresso.getParticipante_id()).orElseThrow(() -> new RuntimeException("Participante não encontrado"));
        Evento evento = eventoRepo.findById(ingresso.getEvento_id()).orElseThrow(() -> new RuntimeException("Evento não encontrado"));
        
        novoIngresso.setParticipante(participante);
        novoIngresso.setEvento(evento);

        return ingressoRepo.save(novoIngresso);
    }

public Ingresso editar(IngressoCompletoDto ingresso, Long id) {

    Ingresso obj = ingressoRepo.findById(id).orElseThrow(() -> new RuntimeException("Ingresso não encontrado"));
    String cpf = ingresso.getParticipante_cpf();
    Participante participante = participanteRepo.findByCpf(cpf).orElseThrow(() -> new RuntimeException("Participante não encontrado"));
    obj.setParticipante(participante);

    return ingressoRepo.save(obj);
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

    public List<IngressoDto> buscarTodosDto() {

        List<IngressoDto> lista = ingressoRepo.buscarTodosDto();

        if (lista.isEmpty()) {
            throw new RuntimeException("Nenhum ingresso cadastrado");
        }

        return lista;
    }

    public List<IngressoCompletoDto> buscarTodosCompletoDto() {

        List<IngressoCompletoDto> lista = ingressoRepo.buscarTodosCompletoDto();

        if (lista.isEmpty()) {
            throw new RuntimeException("Nenhum ingresso cadastrado");
        }

        return lista;
    }
    
    public List<IngressoCompletoDto> buscarPorCampo(String campo, String valor) {

    List<IngressoCompletoDto> lista;

    switch (campo) {

        case "id" -> {
            lista = ingressoRepo.buscarPorId(Long.valueOf(valor));
        }

        case "numero" -> {
            lista = ingressoRepo.buscarPorNumero(valor);
        }

        default -> {
            throw new RuntimeException("Campo de pesquisa inválido");
        }
    }

    if (lista.isEmpty()) {
        throw new RuntimeException("Nenhum ingresso encontrado");
    }

    return lista;
}
}
