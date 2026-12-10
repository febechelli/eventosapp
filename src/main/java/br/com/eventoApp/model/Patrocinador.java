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
import jakarta.persistence.Table;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import java.util.List;

/**
 *
 * @author Felipe
 */
@Entity
@Table(name = "patrocinadores")
public class Patrocinador {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 45)
    @NotBlank
    private String nome;

    @Column(nullable = false, length = 45, unique = true)
    @NotBlank
    @Email
    private String email;

    @Column(nullable = false, length = 11, unique = true)
    @NotBlank
    @Pattern(regexp = "\\d{11}")
    private String telefone;

    @Column(nullable = false, length = 14, unique = true)
    @NotBlank
    @Pattern(regexp = "\\d{14}")
    private String cnpj;

    @Column(nullable = false, length = 45)
    @NotBlank
    private String responsavel;

    @OneToMany(mappedBy = "patrocinador")
    @JsonManagedReference
    private List<EventoPatrocinado> eventoPatrocinado;

    public Patrocinador() {
    }

    public Patrocinador(Long id, String nome, String email, String telefone, String cnpj, String responsavel) {
        this.id = id;
        this.nome = nome;
        this.email = email;
        this.telefone = telefone;
        this.cnpj = cnpj;
        this.responsavel = responsavel;
    }

    public Patrocinador(String nome, String email, String telefone, String cnpj, String responsavel) {
        this.nome = nome;
        this.email = email;
        this.telefone = telefone;
        this.cnpj = cnpj;
        this.responsavel = responsavel;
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

    public String getCnpj() {
        return cnpj;
    }

    public String getResponsavel() {
        return responsavel;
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

    public void setCnpj(String cnpj) {
        this.cnpj = cnpj;
    }

    public void setResponsavel(String responsavel) {
        this.responsavel = responsavel;
    }

    @Override
    public String toString() {
        return nome;
    }

}
