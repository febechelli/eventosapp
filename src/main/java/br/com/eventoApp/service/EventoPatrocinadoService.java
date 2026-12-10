/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.eventoApp.service;


import br.com.eventoApp.model.EventoPatrocinado;
import br.com.eventoApp.repository.EventoPatrocinadoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 *
 * @author Felipe
 */
@Service
public class EventoPatrocinadoService {
    
    @Autowired
    private EventoPatrocinadoRepository epRepo;
    
}
