/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package br.com.eventoApp.repository;

import br.com.eventoApp.dto.FuncionarioCompletoDto;
import br.com.eventoApp.dto.FuncionarioDto;
import br.com.eventoApp.model.Funcionario;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

/**
 *
 * @author Felipe
 */
@Repository
public interface FuncionarioRepository extends JpaRepository<Funcionario, Long> {

    @Query("""
       SELECT new br.com.eventoApp.dto.FuncionarioDto(
           f.nome,
           f.email, 
           f.telefone,
           f.cpf,
           f.nascimento,
           f.setor,
           e.id
       )
       FROM Funcionario f
       LEFT JOIN f.equipe e
       """)
    List<FuncionarioDto> buscarTodosDto();

    @Query("""
       SELECT new br.com.eventoApp.dto.FuncionarioCompletoDto(
           f.id,
           f.nome,
           f.email,
           f.telefone,
           f.cpf,
           f.nascimento,
           f.setor,
           e.id,
           e.nome
       )
       FROM Funcionario f
       LEFT JOIN f.equipe e
       """)
    List<FuncionarioCompletoDto> buscarTodosCompletoDto();

    @Query("""
    SELECT new br.com.eventoApp.dto.FuncionarioCompletoDto(
        f.id,
        f.nome,
        f.email,
        f.telefone,
        f.cpf,
        f.nascimento,
        f.setor,
        e.id,
        e.nome
    )
    FROM Funcionario f
    LEFT JOIN f.equipe e
    WHERE f.id = :id
""")
    List<FuncionarioCompletoDto> buscarPorId(Long id);

    @Query("""
    SELECT new br.com.eventoApp.dto.FuncionarioCompletoDto(
        f.id,
        f.nome,
        f.email,
        f.telefone,
        f.cpf,
        f.nascimento,
        f.setor,
        e.id,
        e.nome
    )
    FROM Funcionario f
    LEFT JOIN f.equipe e
    WHERE f.cpf = :cpf
""")
    List<FuncionarioCompletoDto> buscarPorCpf(String cpf);
    
    @Query("""
    SELECT new br.com.eventoApp.dto.FuncionarioCompletoDto(
        f.id,
        f.nome,
        f.email,
        f.telefone,
        f.cpf,
        f.nascimento,
        f.setor,
        e.id,
        e.nome
    )
    FROM Funcionario f
    LEFT JOIN f.equipe e
    WHERE f.id = :id
""")
Optional<FuncionarioCompletoDto> buscarIdCompletoDto(@Param("id") Long id);
}
