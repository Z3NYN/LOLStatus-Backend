package com.br.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.br.exception.ResourceNotFoundException;
import com.br.model.Jogador;
import com.br.repository.JogadorRepository;

// Controller da entidade Jogador
@RestController
@RequestMapping("/cjogador")
public class JogadorController {

    @Autowired
    private JogadorRepository jogadorRepository;

    // Listar todos
    @GetMapping("/jogador")
    public List<Jogador> getAllJogador() {
        return jogadorRepository.findAll(Sort.by(Sort.Direction.ASC, "nick"));
    }

    // Consultar por código
    @GetMapping("/jogador/{codigo}")
    public ResponseEntity<Jogador> getJogadorById(@PathVariable Long codigo) {
        Jogador jogador = jogadorRepository.findById(codigo)
                .orElseThrow(() -> new ResourceNotFoundException("Jogador não encontrado"));

        return ResponseEntity.ok(jogador);
    }

    // Inserir
    @PostMapping("/jogador")
    public Jogador createJogador(@RequestBody Jogador jogador) {
        return jogadorRepository.save(jogador);
    }

    // Alterar
    @PutMapping("/jogador/{codigo}")
    public ResponseEntity<Jogador> updateJogador(@PathVariable Long codigo, @RequestBody Jogador jogadorDetalhes) {
        Jogador jogador = jogadorRepository.findById(codigo)
                .orElseThrow(() -> new ResourceNotFoundException("Jogador não encontrado"));

        jogador.setNick(jogadorDetalhes.getNick());
        jogador.setElo(jogadorDetalhes.getElo());
        jogador.setNivelConta(jogadorDetalhes.getNivelConta());
        jogador.setDataCadastro(jogadorDetalhes.getDataCadastro());
        jogador.setPremium(jogadorDetalhes.isPremium());

        Jogador jogadorAtualizado = jogadorRepository.save(jogador);
        return ResponseEntity.ok(jogadorAtualizado);
    }

    // Excluir
    @DeleteMapping("/jogador/{codigo}")
    public ResponseEntity<String> deleteJogador(@PathVariable Long codigo) {
        Jogador jogador = jogadorRepository.findById(codigo)
                .orElseThrow(() -> new ResourceNotFoundException("Jogador não encontrado"));

        jogadorRepository.delete(jogador);

        return ResponseEntity.ok("Jogador excluido com sucesso");
    }
}