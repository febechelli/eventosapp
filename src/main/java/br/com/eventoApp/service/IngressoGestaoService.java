/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.eventoApp.service;

import br.com.eventoApp.dto.IngressoGestaoDto;
import br.com.eventoApp.model.Evento;
import br.com.eventoApp.repository.EventoRepository;
import br.com.eventoApp.repository.IngressoRepository;
import java.math.BigDecimal;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

/**
 *
 * @author Felipe
 */
@Service
@RequiredArgsConstructor
public class IngressoGestaoService {

    private final IngressoRepository ingressoRepository;
    private final EventoRepository eventoRepository;

    public IngressoGestaoDto consultarIngressos(Long eventoId) {

        Evento evento = eventoRepository.findById(eventoId)
                .orElseThrow(() -> new RuntimeException("Evento não encontrado"));

        int total = ingressoRepository.countByEventoId(eventoId);
        int vendidos = ingressoRepository.countByEventoIdAndParticipanteIsNotNull(eventoId);
        int disponiveis = total - vendidos;
        BigDecimal arrecadado = ingressoRepository.calcularValorArrecadado(eventoId);
        BigDecimal valorMedio = ingressoRepository.calcularValorMedio(eventoId);

        double percentualVendido = 0;

        if (total > 0) {
            percentualVendido = (double) vendidos / total * 100;
        }

        boolean esgotado = total > 0 && vendidos >= total;

        return new IngressoGestaoDto(
                evento.getId(),
                evento.getNome(),
                total,
                vendidos,
                disponiveis,
                arrecadado,
                valorMedio,
                percentualVendido,
                100 - percentualVendido,
                esgotado
        );
    }
}
