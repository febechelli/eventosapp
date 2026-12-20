/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.eventoApp.dto;

import java.time.LocalDate;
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
public class EventoCompletoDto {

    private Long id;
    private String nome;
    private String descricao;
    private String local;
    private Integer capacidade;
    private LocalDate data;

}
