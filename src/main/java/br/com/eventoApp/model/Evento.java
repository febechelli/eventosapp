/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.eventoApp.model;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

import java.time.LocalDate;
import java.util.List;

/**
 *
 * @author Felipe
 */
@Entity
@Table(name = "eventos")
public class Evento {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 45)
    @Size(max = 45)
    private String nome;

    @Column(nullable = false, length = 255)
    @NotBlank
    @Size(max = 255)
    private String descricao;

    @Column(nullable = false, length = 45)
    @NotBlank
    @Size(max = 45)
    private String local;

    @Column(nullable = false)
    @NotNull
    @Positive
    private Integer capacidade;

    @Column(nullable = false)
    @NotNull
    @Future
    private LocalDate data;

    @OneToMany(mappedBy = "evento")
    @JsonManagedReference
    private List<Equipe> equipe;

    @OneToMany(mappedBy = "evento")
    @JsonManagedReference
    private List<Ingresso> ingresso;

    @OneToMany(mappedBy = "evento")
    @JsonManagedReference
    private List<EventoPatrocinado> eventoPatrocinado;

    public Evento() {
    }

    public Evento(Long id, String nome, String descricao, String local, Integer capacidade, LocalDate data) {
        this.id = id;
        this.nome = nome;
        this.descricao = descricao;
        this.local = local;
        this.capacidade = capacidade;
        this.data = data;
    }

    public Evento(String nome, String descricao, String local, Integer capacidade, LocalDate data) {
        this.nome = nome;
        this.descricao = descricao;
        this.local = local;
        this.capacidade = capacidade;
        this.data = data;
    }

    public Long getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public String getDescricao() {
        return descricao;
    }

    public String getLocal() {
        return local;
    }

    public Integer getCapacidade() {
        return capacidade;
    }

    public LocalDate getData() {
        return data;
    }

    public List<Equipe> getEquipe() {
        return equipe;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public void setLocal(String local) {
        this.local = local;
    }

    public void setCapacidade(Integer capacidade) {
        this.capacidade = capacidade;
    }

    public void setData(LocalDate data) {
        this.data = data;
    }

    @Override
    public String toString() {
        return nome;
    }

}
