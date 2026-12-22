/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package br.com.eventoApp.repository;

import br.com.eventoApp.dto.EventoPatrocinadoCompletoDto;
import br.com.eventoApp.model.EventoPatrocinado;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

/**
 *
 * @author Felipe
 */
@Repository
public interface EventoPatrocinadoRepository extends JpaRepository<EventoPatrocinado, Long> {

    @Query("""
    SELECT new br.com.eventoApp.dto.EventoPatrocinadoCompletoDto(
        ep.id,
        e.id,
        e.nome,
        p.id,
        p.nome,
        p.cnpj,
        ep.valor
    )
    FROM EventoPatrocinado ep
    JOIN ep.evento e
    JOIN ep.patrocinador p
""")
    List<EventoPatrocinadoCompletoDto> buscarTodosCompletoDto();

}
