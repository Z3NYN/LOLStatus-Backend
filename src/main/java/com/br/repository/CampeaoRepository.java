package com.br.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.br.model.Campeao;

// Repository da entidade Campeao
public interface CampeaoRepository extends JpaRepository<Campeao, Long> {

}