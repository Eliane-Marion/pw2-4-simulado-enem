CREATE DATABASE EscolaDB;


USE EscolaDB;

CREATE TABLE MetaSimuladoEnem (
    id BIGINT IDENTITY(1,1) PRIMARY KEY,
    nomeAluno VARCHAR(100) NOT NULL,
    cursoDesejado VARCHAR(100) NOT NULL,
    notaCorteAlvo FLOAT NOT NULL,
    notaHumanas FLOAT,
    notaNatureza FLOAT,
    notaMatematica FLOAT,
    notaLinguagens FLOAT,
    notaRedacao FLOAT,
    mediaFinal FLOAT,
    atingiuMeta BIT
);