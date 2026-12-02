package com.example.enem.service;

import com.example.enem.entity.MetaSimuladoEnem;
import com.example.enem.repository.MetaSimuladoEnemRepository;

import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class MetaSimuladoEnemService {

    private final MetaSimuladoEnemRepository repository;

    public MetaSimuladoEnemService(
            MetaSimuladoEnemRepository repository) {
        this.repository = repository;
    }

    public List<MetaSimuladoEnem> listar() {
        return repository.findAll();
    }

    public MetaSimuladoEnem buscar(Long id) {
        return repository.findById(id)
                .orElseThrow(() ->
                    new RuntimeException("Simulado não encontrado"));
    }

    public MetaSimuladoEnem salvar(MetaSimuladoEnem dados) {

        calcularMeta(dados);

        return repository.save(dados);
    }

    public MetaSimuladoEnem editar(Long id, MetaSimuladoEnem dados) {

        MetaSimuladoEnem existente = buscar(id);

        dados.setId(existente.getId());

        calcularMeta(dados);

        return repository.save(dados);
    }

    public void excluir(Long id) {
        MetaSimuladoEnem existente = buscar(id);
        repository.delete(existente);
    }

    private void calcularMeta(MetaSimuladoEnem dados) {

        double media = (
            dados.getNotaHumanas() +
            dados.getNotaNatureza() +
            dados.getNotaMatematica() +
            dados.getNotaLinguagens() +
            dados.getNotaRedacao()
        ) / 5.0;

        dados.setMediaFinal(
            Math.round(media * 100.0) / 100.0
        );

        dados.setAtingiuMeta(
            dados.getMediaFinal() >= dados.getNotaCorteAlvo()
        );
    }
}