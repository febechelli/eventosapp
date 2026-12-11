/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.eventoApp.dto;

import java.math.BigDecimal;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 *
 * @author Felipe
 */

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class IngressoGestaoDto {

    private Long eventoId;
    private String nomeEvento;

    // Quantidade
    private Integer totalIngressos;
    private Integer ingressosVendidos;
    private Integer ingressosDisponiveis;

    // Financeiro
    private BigDecimal valorArrecadado;
    private BigDecimal valorMedio;

    // Desempenho
    private Double percentualVendido;
    private Double percentualDisponivel;

    private Boolean eventoEsgotado;
}
