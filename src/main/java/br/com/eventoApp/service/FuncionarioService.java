/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.eventoApp.service;

import br.com.eventoApp.dto.FuncionarioCompletoDto;
import br.com.eventoApp.dto.FuncionarioDto;
import br.com.eventoApp.model.Equipe;
import br.com.eventoApp.model.Funcionario;
import br.com.eventoApp.repository.EquipeRepository;
import br.com.eventoApp.repository.FuncionarioRepository;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

/**
 *
 * @author Felipe
 */
@Service
@RequiredArgsConstructor
public class FuncionarioService {

    private final FuncionarioRepository funcionarioRepo;
    private final EquipeRepository equipeRepo;

    public Funcionario salvar(FuncionarioDto funcionario) {

        Funcionario novoObj = new Funcionario();
        Long id = funcionario.getEquipe_id();

        novoObj.setNome(funcionario.getNome());
        novoObj.setEmail(funcionario.getEmail());
        novoObj.setTelefone(funcionario.getTelefone());
        novoObj.setCpf(funcionario.getCpf());
        novoObj.setNascimento(funcionario.getNascimento());
        novoObj.setSetor(funcionario.getSetor());

        if (id == null) {
            return funcionarioRepo.save(novoObj);
        } else {
            Equipe equipe = equipeRepo.findById(id).orElseThrow(() -> new RuntimeException("Equipe não encontrada"));
            novoObj.setEquipe(equipe);
            return funcionarioRepo.save(novoObj);
        }
    }

    public Funcionario editar(Funcionario funcionario, Long id) {
        Funcionario obj = funcionarioRepo.findById(id).orElseThrow(() -> new RuntimeException("Funcionário não encontrado"));
        return obj;
    }

    public void excluir(Long id) {
        funcionarioRepo.deleteById(id);
    }

    public List<Funcionario> buscarTodos() {
        List<Funcionario> lista = funcionarioRepo.findAll();
        if (lista.isEmpty()) {
            throw new RuntimeException("Nenhuma funcionário cadastrado");
        }
        return lista;
    }

    public Funcionario buscarId(Long id) {
        Funcionario obj = funcionarioRepo.findById(id).orElseThrow(() -> new RuntimeException("Funcionário não encontrado"));
        return obj;
    }

    public List<FuncionarioDto> buscarTodosDto() {

        List<FuncionarioDto> lista = funcionarioRepo.buscarTodosDto();

        if (lista.isEmpty()) {
            throw new RuntimeException("Nenhum funcionário cadastrado");
        }

        return lista;
    }

    public List<FuncionarioCompletoDto> buscarTodosCompletoDto() {

        List<FuncionarioCompletoDto> lista = funcionarioRepo.buscarTodosCompletoDto();

        if (lista.isEmpty()) {
            throw new RuntimeException("Nenhum funcionário cadastrado");
        }

        return lista;
    }
    
    public List<FuncionarioCompletoDto> buscarPorCampo(String campo, String valor) {

    List<FuncionarioCompletoDto> lista;

    switch (campo) {

        case "id" -> {
            lista = funcionarioRepo.buscarPorId(Long.valueOf(valor));
        }

        case "cpf" -> {
            lista = funcionarioRepo.buscarPorCpf(valor);
        }

        default -> {
            throw new RuntimeException("Campo de pesquisa inválido");
        }
    }

    if (lista.isEmpty()) {
        throw new RuntimeException("Nenhum funcionário encontrado");
    }

    return lista;
}
    
    public FuncionarioCompletoDto buscarIdCompletoDto(Long id) {

    return funcionarioRepo.buscarIdCompletoDto(id)
            .orElseThrow(() -> new RuntimeException("Funcionário não encontrado"));
}
    
    public FuncionarioDto buscarIdDto(Long id) {

    Funcionario funcionario = funcionarioRepo.findById(id)
            .orElseThrow(() -> new RuntimeException("Funcionário não encontrado"));

    return new FuncionarioDto(
            funcionario.getNome(),
            funcionario.getEmail(),
            funcionario.getTelefone(),
            funcionario.getCpf(),
            funcionario.getNascimento(),
            funcionario.getSetor(),
            funcionario.getEquipe() != null
                    ? funcionario.getEquipe().getId()
                    : null
    );
}

}
