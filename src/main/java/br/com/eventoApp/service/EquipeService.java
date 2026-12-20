/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.eventoApp.service;

import br.com.eventoApp.dto.EquipeCompletoDto;
import br.com.eventoApp.dto.EquipeDto;
import br.com.eventoApp.model.Equipe;
import br.com.eventoApp.model.Evento;
import br.com.eventoApp.repository.EquipeRepository;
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
public class EquipeService {

    private final EquipeRepository equipeRepo;
    private final EventoRepository eventoRepo;

    public Equipe salvar(EquipeDto equipe) {
        
        Equipe novoObj = new Equipe();
        novoObj.setNome(equipe.getNome());
        
        Long id = equipe.getEvento_id();
        
        if(id == null){
        return equipeRepo.save(novoObj);
        } else{
        Evento evento = eventoRepo.findById(id).orElseThrow(() -> new RuntimeException("Participante não encontrado"));
        novoObj.setEvento(evento);
        return equipeRepo.save(novoObj);
        }
        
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
    
       public List<EquipeCompletoDto> buscarTodosCompletoDto() {
        List<EquipeCompletoDto> lista = equipeRepo.buscarTodosCompletoDto();
        if (lista.isEmpty()) {
            throw new RuntimeException("Nenhuma equipe cadastrada");
        }
        return lista;
    }
       
        public List<EquipeDto> buscarTodosDto() {
        List<EquipeDto> lista = equipeRepo.buscarTodosDto();
        if (lista.isEmpty()) {
            throw new RuntimeException("Nenhuma equipe cadastrada");
        }
        return lista;
    }

}
    