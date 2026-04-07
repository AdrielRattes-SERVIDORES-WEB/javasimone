package com.example.mongoapp.dto;


import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CompraRequestDTO {

    @NotBlank(message = "Usuario é obrigatório")
    private String usuarioId;

    @NotBlank(message = "Produto é obrigatório")
    private String produtoId;

    @NotNull(message = "Quantidade é obrigatória")
    @Min(value = 1, message = "Quantidade deve ser no mínimo 1")
    private Integer quantidade;

    // getters e setters
}
