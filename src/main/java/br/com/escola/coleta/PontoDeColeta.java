package br.com.escola.coleta;

import java.util.UUID;

public record PontoDeColeta(
        UUID id,
        String nome,
        String endereco,
        String bairro,
        MaterialAceito materialAceito) {}
