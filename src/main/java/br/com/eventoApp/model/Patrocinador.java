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
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 *
 * @author Felipe
 */
@Entity
@Table(name = "patrocinadores")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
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
    @JsonManagedReference("patrocinador-eventos")
    private List<EventoPatrocinado> eventoPatrocinado;

    @Override
    public String toString() {
        return nome;
    }

}
