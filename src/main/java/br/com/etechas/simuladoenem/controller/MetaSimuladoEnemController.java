package br.com.etechas.simuladoenem.controller;

import br.com.etechas.simuladoenem.entidades.MetaSimuladoEnem;
import br.com.etechas.simuladoenem.repository.MetaSimuladoEnemRepository;
import br.com.etechas.simuladoenem.service.MetaSimuladoEnemService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/metas-enem")
public class MetaSimuladoEnemController {

    private final MetaSimuladoEnemRepository repository;
    private final MetaSimuladoEnemService service;

    public MetaSimuladoEnemController(
            MetaSimuladoEnemRepository repository,
            MetaSimuladoEnemService service) {

        this.repository = repository;
        this.service = service;
    }
    @GetMapping
    public ResponseEntity<List<MetaSimuladoEnem>> listar() {
        return ResponseEntity.ok(repository.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<MetaSimuladoEnem> buscarPorId(@PathVariable Long id) {
        return repository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<MetaSimuladoEnem> cadastrar(
            @RequestBody MetaSimuladoEnem meta) {

        MetaSimuladoEnem novaMeta = service.salvarSimulado(meta);

        return ResponseEntity.status(HttpStatus.CREATED).body(novaMeta);
    }


    @PutMapping("/{id}")
    public ResponseEntity<MetaSimuladoEnem> atualizar(
            @PathVariable Long id,
            @RequestBody MetaSimuladoEnem dados) {

        return repository.findById(id)
                .map(meta -> {
                    meta.setNomeAluno(dados.getNomeAluno());
                    meta.setCursoDesejado(dados.getCursoDesejado());
                    meta.setNotaCorteAlvo(dados.getNotaCorteAlvo());
                    meta.setNotaHumanas(dados.getNotaHumanas());
                    meta.setNotaNatureza(dados.getNotaNatureza());
                    meta.setNotaMatematica(dados.getNotaMatematica());
                    meta.setNotaLinguagens(dados.getNotaLinguagens());
                    meta.setNotaRedacao(dados.getNotaRedacao());

                    return ResponseEntity.ok(
                            service.salvarSimulado(meta)
                    );
                })
                .orElse(ResponseEntity.notFound().build());
    }


    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {

        if (!repository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }

        repository.deleteById(id);

        return ResponseEntity.noContent().build();
    }
}
