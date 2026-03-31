package com.br.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.br.model.Jogador;

// Repository da entidade Jogador
public interface JogadorRepository extends JpaRepository<Jogador, Long> {

}