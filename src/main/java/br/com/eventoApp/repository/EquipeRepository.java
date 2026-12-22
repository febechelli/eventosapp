/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package br.com.eventoApp.repository;

import br.com.eventoApp.dto.EquipeCompletoDto;
import br.com.eventoApp.dto.EquipeDto;
import br.com.eventoApp.model.Equipe;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

/**
 *
 * @author Felipe
 */
@Repository
public interface EquipeRepository extends JpaRepository<Equipe, Long> {

    @Query("""
        SELECT new br.com.eventoApp.dto.EquipeCompletoDto(
            e.id,
            e.nome,
            ev.id,
            ev.nome
        )
        FROM Equipe e
        LEFT JOIN e.evento ev
    """)
    List<EquipeCompletoDto> buscarTodosCompletoDto();
    
    
        @Query("""
        SELECT new br.com.eventoApp.dto.EquipeDto(
            e.nome,
            ev.id
        )
        FROM Equipe e
        LEFT JOIN e.evento ev
        """)
        List<EquipeDto> buscarTodosDto();
      
}
