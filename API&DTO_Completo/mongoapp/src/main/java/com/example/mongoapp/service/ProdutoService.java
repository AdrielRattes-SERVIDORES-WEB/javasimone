package com.example.mongoapp.service;


import java.util.List;

import org.springframework.stereotype.Service;

import com.example.mongoapp.dto.ProdutoRequestDTO;
import com.example.mongoapp.model.Produto;
import com.example.mongoapp.repository.ProdutoRepository;

@Service
public class ProdutoService {

    private final ProdutoRepository repository;

    public ProdutoService(ProdutoRepository repository) {
        this.repository = repository;
    }

    public Produto salvar(ProdutoRequestDTO dto) {

        Produto produto = new Produto();
        produto.setNome(dto.getNome());
        produto.setDescricao(dto.getDescricao());
        produto.setPreco(dto.getPreco());
        produto.setEstoque(dto.getEstoque());

        return repository.save(produto);
    }

    public List<Produto> listar() {
        return repository.findAll();
    }
}