
package br.com.eventoApp.dto;

import java.time.LocalDate;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 *
 * @author Felipe
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class FuncionarioDto {
    
    private Long id;
    private String nome;
    private String email;
    private String telefone;
    private String cpf;
    private LocalDate nascimento;
    private String setor;
    private Long equipe_id;
    private String equipe_nome;
    
}
