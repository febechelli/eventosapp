/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package br.com.eventoApp.repository;

import br.com.eventoApp.dto.ParticipanteCompletoDto;
import br.com.eventoApp.dto.ParticipanteDto;
import br.com.eventoApp.model.Participante;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

/**
 *
 * @author Felipe
 */
@Repository
public interface ParticipanteRepository extends JpaRepository<Participante, Long> {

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

}
