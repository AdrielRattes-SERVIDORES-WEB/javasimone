package com.example.mongoapp.model;


import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import lombok.Getter;
import lombok.Setter;


@Getter
@Setter
@Document(collection = "compras")
public class Compra {

    @Id
    private String id;

    private String usuarioId;
    private String produtoId;

    private Integer quantidade;
    private Double valorTotal;

    // getters e setters
}