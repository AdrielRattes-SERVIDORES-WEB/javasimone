package com.example.mongoapp.service;



import org.springframework.stereotype.Service;

import com.example.mongoapp.dto.CompraRequestDTO;
import com.example.mongoapp.model.Compra;
import com.example.mongoapp.model.Produto;
import com.example.mongoapp.repository.CompraRepository;
import com.example.mongoapp.repository.ProdutoRepository;

@Service
public class CompraService {

    private final ProdutoRepository produtoRepository;
    private final CompraRepository compraRepository;

    public CompraService(ProdutoRepository produtoRepository,
                         CompraRepository compraRepository) {
        this.produtoRepository = produtoRepository;
        this.compraRepository = compraRepository;
    }

    public Compra realizarCompra(CompraRequestDTO dto) {

        Produto produto = produtoRepository.findById(dto.getProdutoId())
                .orElseThrow(() -> new RuntimeException("Produto não encontrado"));

        // REGRA DE NEGÓCIO
        if (dto.getQuantidade() > produto.getEstoque()) {
            throw new RuntimeException("Estoque insuficiente");
        }

        Double total = produto.getPreco() * dto.getQuantidade();

        // ATUALIZA ESTOQUE
        produto.setEstoque(produto.getEstoque() - dto.getQuantidade());
        produtoRepository.save(produto);

        Compra compra = new Compra();
        compra.setUsuarioId(dto.getUsuarioId());
        compra.setProdutoId(dto.getProdutoId());
        compra.setQuantidade(dto.getQuantidade());
        compra.setValorTotal(total);

        return  compraRepository.save(compra);
    }
}
