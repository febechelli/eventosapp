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
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 *
 * @author Felipe
 */
@Entity
@Table(name = "funcionarios")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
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
    @Email(message = "Email deve ser único")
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
    @Past(message = "deve ser uma data passada")
    private LocalDate nascimento;

    @Column(nullable = false, length = 10)
    @NotBlank
    private String setor;

    @ManyToOne
    @JoinColumn(name = "equipe_id", nullable = true)
    @JsonBackReference("equipe-funcionarios")
    private Equipe equipe;

    public Funcionario(String nome, String email, String telefone, String cpf, LocalDate nascimento, String setor) {
        this.nome = nome;
        this.email = email;
        this.telefone = telefone;
        this.cpf = cpf;
        this.nascimento = nascimento;
        this.setor = setor;

    }
}
