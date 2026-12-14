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
    public class IngressoDto {

        private Long id;
        private String tipo;
        private BigDecimal valor;
        private String disponibilidade;
        private String numero;
        private String participante_id;
        private String participante_nome;
        private String participante_cpf;
        private Long evento_id;
        private String evento_nome;

    }
