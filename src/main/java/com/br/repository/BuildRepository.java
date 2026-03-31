package com.br.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.br.model.Build;

// Repository da entidade Build
public interface BuildRepository extends JpaRepository<Build, Long> {

}