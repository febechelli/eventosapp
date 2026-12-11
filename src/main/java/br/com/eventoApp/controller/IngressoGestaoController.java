/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.eventoApp.controller;

import br.com.eventoApp.dto.IngressoGestaoDto;
import br.com.eventoApp.service.IngressoGestaoService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 *
 * @author Felipe
 */
@RestController
@RequestMapping("/gestao/ingressos")
@RequiredArgsConstructor
public class IngressoGestaoController {

    private final IngressoGestaoService ingressoGestaoService;

    @GetMapping("/{eventoId}")
    public IngressoGestaoDto consultarIngressos(@PathVariable Long eventoId) {

        return ingressoGestaoService.consultarIngressos(eventoId);
    }
}
