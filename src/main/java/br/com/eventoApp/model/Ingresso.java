/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.eventoApp.model;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.math.BigDecimal;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 *
 * @author Felipe
 */
@Entity
@Table(name = "ingressos")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Ingresso {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 10)
    @NotBlank
    private String tipo;

    @Column(nullable = false, precision = 10, scale = 2)
    @NotNull
    private BigDecimal valor;

    @Column(nullable = false, length = 3)
    @NotBlank
    private String disponibilidade;

    @Column(nullable = false, length = 5)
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

    public Ingresso(String tipo, BigDecimal valor, String disponibilidade, String numero) {
        this.tipo = tipo;
        this.valor = valor;
        this.disponibilidade = disponibilidade;
        this.numero = numero;

    }
}
