package com.example.mongoapp.repository;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.example.mongoapp.model.Compra;


public interface CompraRepository extends MongoRepository<Compra, String> {

}
