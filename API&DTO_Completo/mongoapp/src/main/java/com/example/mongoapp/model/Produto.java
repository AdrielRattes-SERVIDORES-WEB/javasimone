package com.example.mongoapp.model;


import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Document(collection = "produtos")
public class Produto {

    @Id
    private String id;

    private String nome;
    private String descricao;
    private Double preco;
    private Integer estoque;

    // getters e setters
}