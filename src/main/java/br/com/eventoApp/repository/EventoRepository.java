/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package br.com.eventoApp.repository;

import br.com.eventoApp.dto.EventoCompletoDto;
import br.com.eventoApp.dto.EventoDto;
import br.com.eventoApp.model.Evento;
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
public interface EventoRepository extends JpaRepository<Evento, Long> {

    @Query("""
        SELECT new br.com.eventoApp.dto.EventoDto(
            e.id,
            e.nome
        )
        FROM Evento e
    """)
    List<EventoDto> buscarTodosDto();

    @Query("""
    SELECT new br.com.eventoApp.dto.EventoCompletoDto(
        e.id,
        e.nome,
        e.descricao,
        e.local,
        e.capacidade,
        e.data
    )
    FROM Evento e
""")
    List<EventoCompletoDto> buscarTodosCompletoDto();

    @Query("""
    SELECT new br.com.eventoApp.dto.EventoCompletoDto(
        e.id,
        e.nome,
        e.descricao,
        e.local,
        e.capacidade,
        e.data
    )
    FROM Evento e
    WHERE e.id = :id
""")
    List<EventoCompletoDto> buscarPorId(Long id);

    @Query("""
    SELECT new br.com.eventoApp.dto.EventoCompletoDto(
        e.id,
        e.nome,
        e.descricao,
        e.local,
        e.capacidade,
        e.data
    )
    FROM Evento e
    WHERE LOWER(e.local) LIKE LOWER(CONCAT('%', :local, '%'))
""")
    List<EventoCompletoDto> buscarPorLocal(String local);

    @Query("""
    SELECT new br.com.eventoApp.dto.EventoCompletoDto(
        e.id,
        e.nome,
        e.descricao,
        e.local,
        e.capacidade,
        e.data
    )
    FROM Evento e
    WHERE e.id = :id
""")
    Optional<EventoCompletoDto> buscarIdCompletoDto(@Param("id") Long id);

}
