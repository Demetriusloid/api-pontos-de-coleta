package br.com.escola.coleta;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record PontoDeColetaRequest(
        @NotBlank String nome,
        @NotBlank String endereco,
        @NotBlank String bairro,
        @NotNull MaterialAceito materialAceito) {}
