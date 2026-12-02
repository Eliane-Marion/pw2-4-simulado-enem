package com.example.enem.controller;

import com.example.enem.entity.MetaSimuladoEnem;
import com.example.enem.service.MetaSimuladoEnemService;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/metas-enem")
public class MetaSimuladoEnemController {

    private final MetaSimuladoEnemService service;

    public MetaSimuladoEnemController(
            MetaSimuladoEnemService service) {
        this.service = service;
    }

    @GetMapping
    public ResponseEntity<List<MetaSimuladoEnem>> listar() {
        return ResponseEntity.ok(service.listar());
    }

    @GetMapping("/{id}")
    public ResponseEntity<MetaSimuladoEnem> buscar(
            @PathVariable Long id) {
        return ResponseEntity.ok(service.buscar(id));
    }

    @PostMapping
    public ResponseEntity<MetaSimuladoEnem> salvar(
            @Valid @RequestBody MetaSimuladoEnem dados) {

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(service.salvar(dados));
    }

    @PutMapping("/{id}")
    public ResponseEntity<MetaSimuladoEnem> editar(
            @PathVariable Long id,
            @Valid @RequestBody MetaSimuladoEnem dados) {

        return ResponseEntity.ok(service.editar(id, dados));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> excluir(
            @PathVariable Long id) {

        service.excluir(id);

        return ResponseEntity.noContent().build();
    }
}