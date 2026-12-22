/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package br.com.eventoApp.repository;

import br.com.eventoApp.dto.IngressoCompletoDto;
import br.com.eventoApp.dto.IngressoDto;
import br.com.eventoApp.model.Ingresso;
import java.math.BigDecimal;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

/**
 *
 * @author Felipe
 */
@Repository
public interface IngressoRepository extends JpaRepository<Ingresso, Long> {

    // Quantidade de ingressos do evento
    int countByEventoId(Long eventoId);

    // Quantidade de ingressos vendidos
    int countByEventoIdAndParticipanteIsNotNull(Long eventoId);

    // Soma dos valores dos ingressos vendidos
    @Query("""
           SELECT COALESCE(SUM(i.valor), 0)
           FROM Ingresso i
           WHERE i.evento.id = :eventoId
           AND i.participante IS NOT NULL
           """)
    BigDecimal calcularValorArrecadado(@Param("eventoId") Long eventoId);

    // Média dos valores dos ingressos vendidos
    @Query("""
           SELECT COALESCE(AVG(i.valor), 0)
           FROM Ingresso i
           WHERE i.evento.id = :eventoId
           AND i.participante IS NOT NULL
           """)
    BigDecimal calcularValorMedio(@Param("eventoId") Long eventoId);

    @Query("""
       SELECT new br.com.eventoApp.dto.IngressoDto(
           i.tipo,
           i.valor,
           i.disponibilidade,
           i.numero,
           p.id,
           e.id
       )
       FROM Ingresso i
       LEFT JOIN i.participante p
       LEFT JOIN i.evento e
       """)
    List<IngressoDto> buscarTodosDto();

    @Query("""
       SELECT new br.com.eventoApp.dto.IngressoCompletoDto(
           i.id,
           i.tipo,
           i.valor,
           i.disponibilidade,
           i.numero,
           p.id,
           p.nome,
           p.cpf,
           e.id,
           e.nome
       )
       FROM Ingresso i
       LEFT JOIN i.participante p
       LEFT JOIN i.evento e
       """)
    List<IngressoCompletoDto> buscarTodosCompletoDto();

    @Query("""
    SELECT new br.com.eventoApp.dto.IngressoCompletoDto(
        i.id,
        i.tipo,
        i.valor,
        i.disponibilidade,
        i.numero,
        i.participante.id,
        i.participante.nome,
        i.participante.cpf,
        i.evento.id,
        i.evento.nome
    )
    FROM Ingresso i
    WHERE i.id = :id
""")
    List<IngressoCompletoDto> buscarPorId(Long id);

    @Query("""
    SELECT new br.com.eventoApp.dto.IngressoCompletoDto(
        i.id,
        i.tipo,
        i.valor,
        i.disponibilidade,
        i.numero,
        p.id,
        p.nome,
        p.cpf,
        e.id,
        e.nome
    )
    FROM Ingresso i
    LEFT JOIN i.participante p
    LEFT JOIN i.evento e
    WHERE i.numero = :numero
""")
    List<IngressoCompletoDto> buscarPorNumero(String numero);
}
