/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package br.com.eventoApp.repository;

import br.com.eventoApp.dto.ParticipanteCompletoDto;
import br.com.eventoApp.dto.ParticipanteDto;
import br.com.eventoApp.model.Participante;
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
public interface ParticipanteRepository extends JpaRepository<Participante, Long> {
    
    Optional<Participante> findByCpf(String cpf);

    @Query("""
       SELECT new br.com.eventoApp.dto.ParticipanteDto(
           p.id,
           p.nome,
           p.cpf
       )
       FROM Participante p
       """)
    List<ParticipanteDto> buscarTodosDto();

    @Query("""
       SELECT new br.com.eventoApp.dto.ParticipanteCompletoDto(
           p.id,
           p.nome,
           p.email,
           p.telefone,
           p.cpf,
           p.nascimento
       )
       FROM Participante p
       """)
    List<ParticipanteCompletoDto> buscarTodosCompletoDto();

    @Query("""
    SELECT new br.com.eventoApp.dto.ParticipanteCompletoDto(
        p.id,
        p.nome,
        p.email,
        p.telefone,
        p.cpf,
        p.nascimento
    )
    FROM Participante p
    WHERE p.id = :id
""")
    List<ParticipanteCompletoDto> buscarPorId(Long id);

    @Query("""
    SELECT new br.com.eventoApp.dto.ParticipanteCompletoDto(
        p.id,
        p.nome,
        p.email,
        p.telefone,
        p.cpf,
        p.nascimento
    )
    FROM Participante p
    WHERE p.cpf = :cpf
""")
    List<ParticipanteCompletoDto> buscarPorCpf(String cpf);
    
    @Query("""
    SELECT new br.com.eventoApp.dto.ParticipanteCompletoDto(
        p.id,
        p.nome,
        p.email,
        p.telefone,
        p.cpf,
        p.nascimento
    )
    FROM Participante p
    WHERE p.id = :id
""")
Optional<ParticipanteCompletoDto> buscarIdCompletoDto(@Param("id") Long id);

}
