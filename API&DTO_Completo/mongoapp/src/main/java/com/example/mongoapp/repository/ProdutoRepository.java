package com.example.mongoapp.repository;


import org.springframework.data.mongodb.repository.MongoRepository;

import com.example.mongoapp.model.Produto;

public interface ProdutoRepository extends MongoRepository<Produto, String> {
}