package com.br.model;

import java.util.Date;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;

// Entidade da tabela build
@Entity
@Table(name = "build")
public class Build {

    // Chave primária
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long codigo;

    // Nome da build
    @Column(nullable = false, length = 100)
    private String nomeBuild;

    // Rota da build
    @Column(nullable = false, length = 30)
    private String rota;

    // Taxa de vitória
    @Column(nullable = false)
    private double winRate;

    // Data de criação
    @Temporal(TemporalType.DATE)
    @Column(nullable = false)
    private Date dataCriacao;

    // Se é recomendada ou não
    @Column(nullable = false)
    private boolean recomendada;

    // Relacionamento com campeão
    @ManyToOne
    @JoinColumn(name = "campeao_id")
    private Campeao campeao;

    // Relacionamento com jogador
    @ManyToOne
    @JoinColumn(name = "jogador_id")
    private Jogador jogador;

    // Construtor vazio
    public Build() {
    }

    // Construtor com parâmetros
    public Build(Long codigo, String nomeBuild, String rota, double winRate, Date dataCriacao, boolean recomendada,
            Campeao campeao, Jogador jogador) {
        this.codigo = codigo;
        this.nomeBuild = nomeBuild;
        this.rota = rota;
        this.winRate = winRate;
        this.dataCriacao = dataCriacao;
        this.recomendada = recomendada;
        this.campeao = campeao;
        this.jogador = jogador;
    }

    public Long getCodigo() {
        return codigo;
    }

    public void setCodigo(Long codigo) {
        this.codigo = codigo;
    }

    public String getNomeBuild() {
        return nomeBuild;
    }

    public void setNomeBuild(String nomeBuild) {
        this.nomeBuild = nomeBuild;
    }

    public String getRota() {
        return rota;
    }

    public void setRota(String rota) {
        this.rota = rota;
    }

    public double getWinRate() {
        return winRate;
    }

    public void setWinRate(double winRate) {
        this.winRate = winRate;
    }

    public Date getDataCriacao() {
        return dataCriacao;
    }

    public void setDataCriacao(Date dataCriacao) {
        this.dataCriacao = dataCriacao;
    }

    public boolean isRecomendada() {
        return recomendada;
    }

    public void setRecomendada(boolean recomendada) {
        this.recomendada = recomendada;
    }

    public Campeao getCampeao() {
        return campeao;
    }

    public void setCampeao(Campeao campeao) {
        this.campeao = campeao;
    }

    public Jogador getJogador() {
        return jogador;
    }

    public void setJogador(Jogador jogador) {
        this.jogador = jogador;
    }
}