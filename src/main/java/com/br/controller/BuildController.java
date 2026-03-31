package com.br.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.br.exception.ResourceNotFoundException;
import com.br.model.Build;
import com.br.repository.BuildRepository;

// Controller da entidade Build
@RestController
@RequestMapping("/cbuild")
public class BuildController {

    @Autowired
    private BuildRepository buildRepository;

    // Listar todos
    @GetMapping("/build")
    public List<Build> getAllBuild() {
        return buildRepository.findAll(Sort.by(Sort.Direction.ASC, "nomeBuild"));
    }

    // Consultar por código
    @GetMapping("/build/{codigo}")
    public ResponseEntity<Build> getBuildById(@PathVariable Long codigo) {
        Build build = buildRepository.findById(codigo)
                .orElseThrow(() -> new ResourceNotFoundException("Build não encontrada"));

        return ResponseEntity.ok(build);
    }

    // Inserir
    @PostMapping("/build")
    public Build createBuild(@RequestBody Build build) {
        return buildRepository.save(build);
    }

    // Alterar
    @PutMapping("/build/{codigo}")
    public ResponseEntity<Build> updateBuild(@PathVariable Long codigo, @RequestBody Build buildDetalhes) {
        Build build = buildRepository.findById(codigo)
                .orElseThrow(() -> new ResourceNotFoundException("Build não encontrada"));

        build.setNomeBuild(buildDetalhes.getNomeBuild());
        build.setRota(buildDetalhes.getRota());
        build.setWinRate(buildDetalhes.getWinRate());
        build.setDataCriacao(buildDetalhes.getDataCriacao());
        build.setRecomendada(buildDetalhes.isRecomendada());
        build.setCampeao(buildDetalhes.getCampeao());
        build.setJogador(buildDetalhes.getJogador());

        Build buildAtualizada = buildRepository.save(build);
        return ResponseEntity.ok(buildAtualizada);
    }

    // Excluir
    @DeleteMapping("/build/{codigo}")
    public ResponseEntity<String> deleteBuild(@PathVariable Long codigo) {
        Build build = buildRepository.findById(codigo)
                .orElseThrow(() -> new ResourceNotFoundException("Build não encontrada"));

        buildRepository.delete(build);

        return ResponseEntity.ok("Build excluida com sucesso");
    }
}