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

// Entidade da tabela jogador
@Entity
@Table(name = "jogador")
public class Jogador {

    // Chave primária
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long codigo;

    // Nick do jogador
    @Column(nullable = false, length = 80)
    private String nick;

    // Elo do jogador
    @Column(nullable = false, length = 30)
    private String elo;

    // Nível da conta
    @Column(nullable = false)
    private int nivelConta;

    // Data do cadastro
    @Temporal(TemporalType.DATE)
    @Column(nullable = false)
    private Date dataCadastro;

    // Se é premium ou não
    @Column(nullable = false)
    private boolean premium;

    // Construtor vazio
    public Jogador() {
    }

    // Construtor com parâmetros
    public Jogador(Long codigo, String nick, String elo, int nivelConta, Date dataCadastro, boolean premium) {
        this.codigo = codigo;
        this.nick = nick;
        this.elo = elo;
        this.nivelConta = nivelConta;
        this.dataCadastro = dataCadastro;
        this.premium = premium;
    }

    public Long getCodigo() {
        return codigo;
    }

    public void setCodigo(Long codigo) {
        this.codigo = codigo;
    }

    public String getNick() {
        return nick;
    }

    public void setNick(String nick) {
        this.nick = nick;
    }

    public String getElo() {
        return elo;
    }

    public void setElo(String elo) {
        this.elo = elo;
    }

    public int getNivelConta() {
        return nivelConta;
    }

    public void setNivelConta(int nivelConta) {
        this.nivelConta = nivelConta;
    }

    public Date getDataCadastro() {
        return dataCadastro;
    }

    public void setDataCadastro(Date dataCadastro) {
        this.dataCadastro = dataCadastro;
    }

    public boolean isPremium() {
        return premium;
    }

    public void setPremium(boolean premium) {
        this.premium = premium;
    }
}