/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.eventoApp.dto;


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
public class PatrocinadorDto {

    private Long id;
    private String nome;
    private String email;
    private String telefone;
    private String cnpj;
    private String responsavel;
    private Long evento_patrocinado_id;
      private Long evento_patrocinado_valor;
}

