/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.eventoApp.controller;


import br.com.eventoApp.service.EventoPatrocinadoService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 *
 * @author Felipe
 */
@RestController
@RequestMapping("/evento_patrocinado")
@RequiredArgsConstructor
public class EventoPatrocinadoController {
    
    private final EventoPatrocinadoService eventoService;
}
