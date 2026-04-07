package com.example.mongoapp.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UsuarioResponseDTO {

    private String id;
    private String nome;
    private String email;
    private String telefone;

    // getters e setters
}