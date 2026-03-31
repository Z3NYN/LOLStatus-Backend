package com.br.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.br.exception.ResourceNotFoundException;
import com.br.model.Campeao;
import com.br.repository.CampeaoRepository;

// Controller da entidade Campeao
@RestController
@RequestMapping("/ccampeao")
public class CampeaoController {

    @Autowired
    private CampeaoRepository campeaoRepository;

    // Listar todos
    @GetMapping("/campeao")
    public List<Campeao> getAllCampeao() {
        return campeaoRepository.findAll(Sort.by(Sort.Direction.ASC, "nome"));
    }

    // Consultar por código
    @GetMapping("/campeao/{codigo}")
    public ResponseEntity<Campeao> getCampeaoById(@PathVariable Long codigo) {
        Campeao campeao = campeaoRepository.findById(codigo)
                .orElseThrow(() -> new ResourceNotFoundException("Campeao não encontrado"));

        return ResponseEntity.ok(campeao);
    }

    // Inserir
    @PostMapping("/campeao")
    public Campeao createCampeao(@RequestBody Campeao campeao) {
        return campeaoRepository.save(campeao);
    }

    // Alterar
    @PutMapping("/campeao/{codigo}")
    public ResponseEntity<Campeao> updateCampeao(@PathVariable Long codigo, @RequestBody Campeao campeaoDetalhes) {
        Campeao campeao = campeaoRepository.findById(codigo)
                .orElseThrow(() -> new ResourceNotFoundException("Campeao não encontrado"));

        campeao.setNome(campeaoDetalhes.getNome());
        campeao.setFuncaoPrincipal(campeaoDetalhes.getFuncaoPrincipal());
        campeao.setDificuldade(campeaoDetalhes.getDificuldade());
        campeao.setDataLancamento(campeaoDetalhes.getDataLancamento());
        campeao.setAtivo(campeaoDetalhes.isAtivo());

        Campeao campeaoAtualizado = campeaoRepository.save(campeao);
        return ResponseEntity.ok(campeaoAtualizado);
    }

    // Excluir
    @DeleteMapping("/campeao/{codigo}")
    public ResponseEntity<String> deleteCampeao(@PathVariable Long codigo) {
        Campeao campeao = campeaoRepository.findById(codigo)
                .orElseThrow(() -> new ResourceNotFoundException("Campeao não encontrado"));

        campeaoRepository.delete(campeao);

        return ResponseEntity.ok("Campeao excluido com sucesso");
    }
}