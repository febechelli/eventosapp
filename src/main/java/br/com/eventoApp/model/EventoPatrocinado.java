/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.eventoApp.model;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

/**
 *
 * @author Felipe
 */
@Entity
@Table(name = "eventos_patrocinadores")
public class EventoPatrocinado {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    
    private double valor;
    
    @ManyToOne
    @JoinColumn(name = "eventos_id")
    @JsonBackReference
    private Evento evento;
    
    @ManyToOne
    @JoinColumn(name = "patrocinadores_id")
    @JsonBackReference
    private Patrocinador patrocinador;

    public EventoPatrocinado() {
    }
    

    public EventoPatrocinado(double valor, Evento evento, Patrocinador patrocinador) {
        this.valor = valor;
        this.evento = evento;
        this.patrocinador = patrocinador;
    }

    public long getId() {
        return id;
    }

    public double getValor() {
        return valor;
    }

    public Evento getEvento() {
        return evento;
    }

    public Patrocinador getPatrocinador() {
        return patrocinador;
    }

    public void setValor(double valor) {
        this.valor = valor;
    }

    public void setEvento(Evento evento) {
        this.evento = evento;
    }

    public void setPatrocinador(Patrocinador patrocinador) {
        this.patrocinador = patrocinador;
    }
    
  
    
    
    
}
