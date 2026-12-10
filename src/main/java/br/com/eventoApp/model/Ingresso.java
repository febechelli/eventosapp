/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.eventoApp.model;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

/**
 *
 * @author Felipe
 */
@Entity
@Table(name = "ingressos")
public class Ingresso {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    //nullable - configura no SQL  = NOT NULL
    //length - configura no SQL = VARCHAR(50)
    @Column(nullable = false, length = 50)
    //size - configura no JPA | Barra antes de chegar no banco
    //NotBlank - mesma coisa e usado para STRING

    //Importar dependencias do BEAN VALIDATION
    @Size(max = 50)
    @NotBlank
    private String tipo;

    @Column(nullable = false)
    //Usado para não String
    @NotNull
    private Double valor;

    @Column(nullable = false)
    @NotBlank
    private String disponibilidade;

    @Column(nullable = false)
    @NotBlank
    private String numero;

    @ManyToOne
    @JoinColumn(name = "participantes_id")
    @JsonBackReference
    private Participante participante;

    @ManyToOne
    @JoinColumn(name = "eventos_id")
    @JsonBackReference
    @NotNull
    private Evento evento;

    public Ingresso() {
    }

    public Ingresso(Long id, String tipo, Double valor, String disponibilidade, String numero, Participante participante, Evento evento) {
        this.id = id;
        this.tipo = tipo;
        this.valor = valor;
        this.disponibilidade = disponibilidade;
        this.numero = numero;
        this.participante = participante;
        this.evento = evento;
    }

    public Ingresso(String tipo, Double valor, String disponibilidade, String numero) {
        this.tipo = tipo;
        this.valor = valor;
        this.disponibilidade = disponibilidade;
        this.numero = numero;

    }

    public Long getId() {
        return id;
    }

    public String getTipo() {
        return tipo;
    }

    public Double getValor() {
        return valor;
    }

    public String getDisponibilidade() {
        return disponibilidade;
    }

    public String getNumero() {
        return numero;
    }

    public Participante getParticipante() {
        return participante;
    }

    public Evento getEvento() {
        return evento;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public void setValor(Double valor) {
        this.valor = valor;
    }

    public void setDisponibilidade(String disponibilidade) {
        this.disponibilidade = disponibilidade;
    }

    public void setNumero(String numero) {
        this.numero = numero;
    }

    public void setParticipante(Participante participante) {
        this.participante = participante;
    }

    public void setEvento(Evento evento) {
        this.evento = evento;
    }
    
    

}
