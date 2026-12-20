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
public class EventoPatrocinadoCompletoDto {

    private Long id;
    private Long evento_id;
    private String evento_nome;
    private Long patrocinador_id;
    private String patrocinador_nome;
    private String patrocinador_cnpj;
    private BigDecimal valor;
}
