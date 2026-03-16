package br.com.bruno.design_patterns.adapter.input.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record RequestDTO(

        @NotBlank(message = "O campo 'tipoPagamento' é obrigatório.")
        String tipoPagamento,

        @NotNull(message = "O campo 'valor' é obrigatório.")
        Long valor,

        @NotBlank(message = "O campo 'cliente' é obrigatório.")
        String cliente
) {
}
