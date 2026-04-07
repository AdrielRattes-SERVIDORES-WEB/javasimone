package com.example.mongoapp.controller;


import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.mongoapp.dto.ProdutoRequestDTO;
import com.example.mongoapp.model.Produto;
import com.example.mongoapp.service.ProdutoService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/produtos")
public class ProdutoController {

    private final ProdutoService service;

    public ProdutoController(ProdutoService service) {
        this.service = service;
    }

    @PostMapping
    public Produto salvar(@RequestBody @Valid ProdutoRequestDTO dto) {
        return service.salvar(dto);
    }

    @GetMapping
    public List<Produto> listar() {
        return service.listar();
    }
}
