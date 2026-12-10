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
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Past;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import java.time.LocalDate;

/**
 *
 * @author Felipe
 */
@Entity
@Table(name = "funcionarios")
public class Funcionario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 45)
    @NotBlank
    @Size(max = 45)
    private String nome;

    @Column(nullable = false, length = 45, unique = true)
    @NotBlank
    @Email
    private String email;

    @Column(nullable = false, length = 11, unique = true)
    @NotBlank
    @Pattern(regexp = "\\d{11}")
    private String telefone;

    @Column(nullable = false, length = 11, unique = true)
    @NotBlank
    @Pattern(regexp = "\\d{11}")
    private String cpf;

    @Column(nullable = false)
    @NotNull
    @Past
    private LocalDate nascimento;

    @Column(nullable = false, length = 10)
    @NotBlank
    private String setor;

    @ManyToOne
    @JoinColumn(name = "equipes_id")
    @JsonBackReference
    private Equipe equipe;

    public Funcionario() {
    }

    public Funcionario(Long id, String nome, String email, String telefone, String cpf, LocalDate nascimento, String setor) {
        this.id = id;
        this.nome = nome;
        this.email = email;
        this.telefone = telefone;
        this.cpf = cpf;
        this.nascimento = nascimento;
        this.setor = setor;
    }

    public Funcionario(String nome, String email, String telefone, String cpf, LocalDate nascimento, String setor) {
        this.nome = nome;
        this.email = email;
        this.telefone = telefone;
        this.cpf = cpf;
        this.nascimento = nascimento;
        this.setor = setor;

    }

    public Long getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public String getEmail() {
        return email;
    }

    public String getTelefone() {
        return telefone;
    }

    public String getCpf() {
        return cpf;
    }

    public LocalDate getNascimento() {
        return nascimento;
    }

    public String getSetor() {
        return setor;
    }

    public Equipe getEquipe() {
        return equipe;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }

    public void setNascimento(LocalDate nascimento) {
        this.nascimento = nascimento;
    }

    public void setSetor(String setor) {
        this.setor = setor;
    }

    public void setEquipe(Equipe equipe) {
        this.equipe = equipe;
    }

}
