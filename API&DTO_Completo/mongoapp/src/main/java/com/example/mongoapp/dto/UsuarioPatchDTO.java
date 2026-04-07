package com.example.mongoapp.dto;


import jakarta.validation.constraints.Email;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UsuarioPatchDTO {

    private String nome;

    @Email(message = "Email inválido")
    private String email;

    private String telefone;
    private String endereco;

    // getters e setters
}