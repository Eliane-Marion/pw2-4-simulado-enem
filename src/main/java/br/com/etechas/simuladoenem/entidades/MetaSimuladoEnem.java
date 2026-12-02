
package br.com.etechas.simuladoenem.entidades;

import jakarta.validation.constraints.*;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Table(name = "meta_simulado_enem")
@Getter
@Setter
@NoArgsConstructor
public class MetaSimuladoEnem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @NotBlank(message = "O nome do aluno é obrigatório.")
    @Column(name = "nome_aluno", nullable = false, length = 100)
    private String nomeAluno;

    @NotBlank(message = "O curso desejado é obrigatório.")
    @Column(name = "curso_desejado", nullable = false, length = 100)
    private String cursoDesejado;

    @NotNull(message = "A nota de corte é obrigatória.")
    @DecimalMin(value = "0.0", message = "A nota de corte não pode ser negativa.")
    @DecimalMax(value = "1000.0", message = "A nota de corte não pode ultrapassar 1000.")
    @Column(name = "nota_corte_alvo", nullable = false)
    private Double notaCorteAlvo;

    @NotNull(message = "A nota de Humanas é obrigatória.")
    @DecimalMin("0.0")
    @DecimalMax("1000.0")
    @Column(name = "nota_humanas", nullable = false)
    private Double notaHumanas;

    @NotNull(message = "A nota de Natureza é obrigatória.")
    @DecimalMin("0.0")
    @DecimalMax("1000.0")
    @Column(name = "nota_natureza", nullable = false)
    private Double notaNatureza;

    @NotNull(message = "A nota de Matemática é obrigatória.")
    @DecimalMin("0.0")
    @DecimalMax("1000.0")
    @Column(name = "nota_matematica", nullable = false)
    private Double notaMatematica;

    @NotNull(message = "A nota de Linguagens é obrigatória.")
    @DecimalMin("0.0")
    @DecimalMax("1000.0")
    @Column(name = "nota_linguagens", nullable = false)
    private Double notaLinguagens;

    @NotNull(message = "A nota de Redação é obrigatória.")
    @DecimalMin(value = "0.0", message = "A nota de redação não pode ser negativa.")
    @DecimalMax(value = "1000.0", message = "A nota de redação não pode ultrapassar 1000.")
    @Column(name = "nota_redacao", nullable = false)
    private Double notaRedacao;

    @Column(name = "media_final", nullable = false)
    private Double mediaFinal;

    @Column(name = "atingiu_meta", nullable = false)
    private Boolean atingiuMeta;

    @Column(name = "data_cadastro", nullable = false,
            insertable = false, updatable = false)
    private LocalDateTime dataCadastro;
}
