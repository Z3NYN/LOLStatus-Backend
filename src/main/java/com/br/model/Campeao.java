package com.br.model;

import java.util.Date;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;

// Entidade da tabela campeao
@Entity
@Table(name = "campeao")
public class Campeao {

    // Chave primária
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long codigo;

    // Nome do campeão
    @Column(nullable = false, length = 100)
    private String nome;

    // Função principal do campeão
    @Column(nullable = false, length = 50)
    private String funcaoPrincipal;

    // Nível de dificuldade
    @Column(nullable = false)
    private int dificuldade;

    // Data de lançamento
    @Temporal(TemporalType.DATE)
    @Column(nullable = false)
    private Date dataLancamento;

    // Se está ativo ou não
    @Column(nullable = false)
    private boolean ativo;

    // Construtor vazio
    public Campeao() {
    }

    // Construtor com parâmetros
    public Campeao(Long codigo, String nome, String funcaoPrincipal, int dificuldade, Date dataLancamento,
            boolean ativo) {
        this.codigo = codigo;
        this.nome = nome;
        this.funcaoPrincipal = funcaoPrincipal;
        this.dificuldade = dificuldade;
        this.dataLancamento = dataLancamento;
        this.ativo = ativo;
    }

    public Long getCodigo() {
        return codigo;
    }

    public void setCodigo(Long codigo) {
        this.codigo = codigo;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getFuncaoPrincipal() {
        return funcaoPrincipal;
    }

    public void setFuncaoPrincipal(String funcaoPrincipal) {
        this.funcaoPrincipal = funcaoPrincipal;
    }

    public int getDificuldade() {
        return dificuldade;
    }

    public void setDificuldade(int dificuldade) {
        this.dificuldade = dificuldade;
    }

    public Date getDataLancamento() {
        return dataLancamento;
    }

    public void setDataLancamento(Date dataLancamento) {
        this.dataLancamento = dataLancamento;
    }

    public boolean isAtivo() {
        return ativo;
    }

    public void setAtivo(boolean ativo) {
        this.ativo = ativo;
    }
}