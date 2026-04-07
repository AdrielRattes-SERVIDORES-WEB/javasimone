package com.example.mongoapp.controller;


import jakarta.validation.Valid;

import org.springframework.web.bind.annotation.*;

import com.example.mongoapp.dto.CompraRequestDTO;
import com.example.mongoapp.model.Compra;
import com.example.mongoapp.service.CompraService;

@RestController
@RequestMapping("/compras")
public class CompraController {

    
    private final CompraService compraService;

    public CompraController(CompraService compraService) {
        this.compraService = compraService;
    }


    @PostMapping
    public Compra comprar(@RequestBody @Valid CompraRequestDTO dto) {
        return compraService.realizarCompra(dto);
    }
}
