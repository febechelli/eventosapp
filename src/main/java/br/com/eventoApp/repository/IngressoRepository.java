/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package br.com.eventoApp.repository;


import br.com.eventoApp.model.Ingresso;
import java.math.BigDecimal;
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
}
