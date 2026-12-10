/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.eventoApp.model;

import br.com.eventoApp.EventoAppApplication;
import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Size;
import java.util.List;

/**
 *
 * @author Felipe
 */
@Entity
@Table(name = "equipes")
public class Equipe {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "nome", nullable = false, length = 50, unique = true)
    @Size(max = 50)
    private String nome;

    @ManyToOne
    @JoinColumn(name = "eventos_id")
    @JsonBackReference
    private Evento evento;
    
    @OneToMany(mappedBy = "equipe")
    @JsonManagedReference
    private List<Funcionario> funcionario;
    
    public Equipe() {
    }

    public Equipe(Long id, String nome) {
        this.id = id;
        this.nome = nome;

    }

    public Equipe(String nome) {
        this.nome = nome;
       
    }

    public Long getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public Evento getEvento() {
        return evento;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setEvento(Evento evento) {
        this.evento = evento;
    }
    
   @Override
    public String toString() {
        return nome;
    }
    

}
