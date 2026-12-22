/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.eventoApp.service;

import br.com.eventoApp.dto.ParticipanteCompletoDto;
import br.com.eventoApp.dto.ParticipanteDto;
import br.com.eventoApp.model.Participante;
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
public class ParticipanteService {

    private final ParticipanteRepository participanteRepo;

    public Participante salvar(Participante participante) {
        return participanteRepo.save(participante);
    }

    public Participante editar(Participante participante, Long id) {
        Participante obj = participanteRepo.findById(id).orElseThrow(() -> new RuntimeException("Participante não encontrado"));
        return obj;
    }

    public void excluir(Long id) {
        participanteRepo.deleteById(id);
    }

    public List<Participante> buscarTodos() {
        List<Participante> lista = participanteRepo.findAll();
        if (lista.isEmpty()) {
            throw new RuntimeException("Nenhuma participante cadastrado");
        }
        return lista;
    }

    public Participante buscarId(Long id) {
        Participante obj = participanteRepo.findById(id).orElseThrow(() -> new RuntimeException("Participante não encontrado"));
        return obj;
    }

    public List<ParticipanteDto> buscarTodosDto() {
        List<ParticipanteDto> lista = participanteRepo.buscarTodosDto();
        if (lista.isEmpty()) {
            throw new RuntimeException("Nenhum participante cadastrado");
        }
        return lista;
    }

    public List<ParticipanteCompletoDto> buscarTodosCompletoDto() {
        List<ParticipanteCompletoDto> lista = participanteRepo.buscarTodosCompletoDto();
        if (lista.isEmpty()) {
            throw new RuntimeException("Nenhum participante cadastrado");
        }

        return lista;
    }

    public List<ParticipanteCompletoDto> buscarPorCampo(String campo, String valor) {

        List<ParticipanteCompletoDto> lista;

        switch (campo) {

            case "id" -> {
                lista = participanteRepo.buscarPorId(Long.valueOf(valor));
            }

            case "cpf" -> {
                lista = participanteRepo.buscarPorCpf(valor);
            }

            default -> {
                throw new RuntimeException("Campo de pesquisa inválido");
            }
        }

        if (lista.isEmpty()) {
            throw new RuntimeException("Nenhum participante encontrado");
        }

        return lista;
    }

    public ParticipanteDto buscarIdDto(Long id) {

        Participante participante = participanteRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Participante não encontrado"));

        return new ParticipanteDto(
                participante.getId(),
                participante.getNome(),
                participante.getCpf()
        );
    }

    public ParticipanteCompletoDto buscarIdCompletoDto(Long id) {

        return participanteRepo.buscarIdCompletoDto(id)
                .orElseThrow(() -> new RuntimeException("Participante não encontrado"));
    }
}
