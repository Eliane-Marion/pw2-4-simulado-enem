package com.example.enem.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
@Entity
@Table(name = "MetaSimuladoEnem", schema = "dbo")

public class MetaSimuladoEnem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    @Column(name = "nomeAluno", nullable = false, length = 100)
    private String nomeAluno;

    @NotBlank
    @Column(name = "cursoDesejado", nullable = false, length = 100)
    private String cursoDesejado;

    @NotNull
    @DecimalMin("0.0")
    @Column(name = "notaCorteAlvo", nullable = false)
    private Double notaCorteAlvo;

    @NotNull
    @DecimalMin("0.0")
    @DecimalMax("1000.0")
    @Column(name = "notaHumanas")
    private Double notaHumanas;

    @NotNull
    @DecimalMin("0.0")
    @DecimalMax("1000.0")
    @Column(name = "notaNatureza")
    private Double notaNatureza;

    @NotNull
    @DecimalMin("0.0")
    @DecimalMax("1000.0")
    @Column(name = "notaMatematica")
    private Double notaMatematica;

    @NotNull
    @DecimalMin("0.0")
    @DecimalMax("1000.0")
    @Column(name = "notaLinguagens")
    private Double notaLinguagens;

    @NotNull
    @DecimalMin("0.0")
    @DecimalMax("1000.0")
    @Column(name = "notaRedacao")
    private Double notaRedacao;

    @Column(name = "mediaFinal")
    private Double mediaFinal;

    @Column(name = "atingiuMeta")
    private Boolean atingiuMeta;

    public MetaSimuladoEnem() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNomeAluno() {
        return nomeAluno;
    }

    public void setNomeAluno(String nomeAluno) {
        this.nomeAluno = nomeAluno;
    }

    public String getCursoDesejado() {
        return cursoDesejado;
    }

    public void setCursoDesejado(String cursoDesejado) {
        this.cursoDesejado = cursoDesejado;
    }

    public Double getNotaCorteAlvo() {
        return notaCorteAlvo;
    }

    public void setNotaCorteAlvo(Double notaCorteAlvo) {
        this.notaCorteAlvo = notaCorteAlvo;
    }

    public Double getNotaHumanas() {
        return notaHumanas;
    }

    public void setNotaHumanas(Double notaHumanas) {
        this.notaHumanas = notaHumanas;
    }

    public Double getNotaNatureza() {
        return notaNatureza;
    }

    public void setNotaNatureza(Double notaNatureza) {
        this.notaNatureza = notaNatureza;
    }

    public Double getNotaMatematica() {
        return notaMatematica;
    }

    public void setNotaMatematica(Double notaMatematica) {
        this.notaMatematica = notaMatematica;
    }

    public Double getNotaLinguagens() {
        return notaLinguagens;
    }

    public void setNotaLinguagens(Double notaLinguagens) {
        this.notaLinguagens = notaLinguagens;
    }

    public Double getNotaRedacao() {
        return notaRedacao;
    }

    public void setNotaRedacao(Double notaRedacao) {
        this.notaRedacao = notaRedacao;
    }

    public Double getMediaFinal() {
        return mediaFinal;
    }

    public void setMediaFinal(Double mediaFinal) {
        this.mediaFinal = mediaFinal;
    }

    public Boolean getAtingiuMeta() {
        return atingiuMeta;
    }

    public void setAtingiuMeta(Boolean atingiuMeta) {
        this.atingiuMeta = atingiuMeta;
    }
}