/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.eventoApp.dto;

/**
 *
 * @author Felipe
 */
public record UsuarioLoginDto(
        Long id,
        String email,
        String tipo
) {}
