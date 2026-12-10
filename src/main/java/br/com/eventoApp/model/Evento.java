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
import jakarta.validation.constraints.NotBlank;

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

    @Column(nullable = false, length = 50)

    private String nome;

    @Column(nullable = false, length = 250)
    @NotBlank
    private String descricao;

    @Column(nullable = false)
    @NotBlank
    private String local;

    @Column(nullable = false, length = 8)
    @NotBlank
    private String capacidade;

    @Column(nullable = false)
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

    public Evento(Long id, String nome, String descricao, String local, String capacidade, LocalDate data) {
        this.id = id;
        this.nome = nome;
        this.descricao = descricao;
        this.local = local;
        this.capacidade = capacidade;
        this.data = data;
    }

    public Evento(String nome, String descricao, String local, String capacidade, LocalDate data) {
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

    public String getCapacidade() {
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

    public void setCapacidade(String capacidade) {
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
