package br.com.etechas.simuladoenem.service;

import br.com.etechas.simuladoenem.entidades.MetaSimuladoEnem;
import br.com.etechas.simuladoenem.repository.MetaSimuladoEnemRepository;

import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;

@Service
public class MetaSimuladoEnemService {

    private final MetaSimuladoEnemRepository repository;

    public MetaSimuladoEnemService(MetaSimuladoEnemRepository repository) {
        this.repository = repository;
    }

    public MetaSimuladoEnem salvarSimulado(MetaSimuladoEnem dados) {

        if (dados.getNotaRedacao() < 0 || dados.getNotaRedacao() > 1000) {
            throw new IllegalArgumentException(
                    "A nota de redação deve estar entre 0 e 1000."
            );
        }

        double media = (
                dados.getNotaHumanas()
                        + dados.getNotaNatureza()
                        + dados.getNotaMatematica()
                        + dados.getNotaLinguagens()
                        + dados.getNotaRedacao()
        ) / 5.0;

        double mediaArredondada = BigDecimal.valueOf(media)
                .setScale(2, RoundingMode.HALF_UP)
                .doubleValue();

        dados.setMediaFinal(mediaArredondada);

        dados.setAtingiuMeta(
                dados.getMediaFinal() >= dados.getNotaCorteAlvo()
        );

        return repository.save(dados);
    }
}
