/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package br.com.eventoApp.repository;

import br.com.eventoApp.dto.PatrocinadorCompletoDto;
import br.com.eventoApp.dto.PatrocinadorDto;
import br.com.eventoApp.model.Patrocinador;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

/**
 *
 * @author Felipe
 */
@Repository
public interface PatrocinadorRepository extends JpaRepository<Patrocinador, Long> {

       Optional<Patrocinador> findByCnpj(String cnpj);
       
    @Query("""
       SELECT new br.com.eventoApp.dto.PatrocinadorDto(
           p.id,
           p.nome,
           p.cnpj
       )
       FROM Patrocinador p
       """)
    List<PatrocinadorDto> buscarTodosDto();

    @Query("""
       SELECT new br.com.eventoApp.dto.PatrocinadorCompletoDto(
           p.id,
           p.nome,
           p.email,
           p.telefone,
           p.cnpj,
           p.responsavel
       )
       FROM Patrocinador p
       """)
    List<PatrocinadorCompletoDto> buscarTodosCompletoDto();

    @Query("""
    SELECT new br.com.eventoApp.dto.PatrocinadorCompletoDto(
        p.id,
        p.nome,
        p.email,
        p.telefone,
        p.cnpj,
        p.responsavel
    )
    FROM Patrocinador p
    WHERE p.id = :id
""")
    List<PatrocinadorCompletoDto> buscarPorId(Long id);

    @Query("""
    SELECT new br.com.eventoApp.dto.PatrocinadorCompletoDto(
        p.id,
        p.nome,
        p.email,
        p.telefone,
        p.cnpj,
        p.responsavel
    )
    FROM Patrocinador p
    WHERE p.cnpj = :cnpj
""")
    List<PatrocinadorCompletoDto> buscarPorCnpj(String cnpj);
}
