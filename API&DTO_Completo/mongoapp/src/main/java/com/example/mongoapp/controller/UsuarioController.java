package com.example.mongoapp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.mongoapp.dto.UpdateUsuarioDTO;
import com.example.mongoapp.dto.UsuarioPatchDTO;
import com.example.mongoapp.dto.UsuarioRequestDTO;
import com.example.mongoapp.dto.UsuarioResponseDTO;
import com.example.mongoapp.service.UsuarioService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/usuarios")
public class UsuarioController {

    @Autowired
    private UsuarioService usuarioService;

    /*
     * @GetMapping
     * public List<Usuario> listarTodos() {
     * return usuarioService.listarTodos();
     * }
     * 
     * @GetMapping("/{id}")
     * public Optional<Usuario> buscarPorId(@PathVariable String id) {
     * return usuarioService.buscarPorId(id);
     * }
     * 
     * @PostMapping
     * public Usuario criar(@RequestBody Usuario usuario) {
     * return usuarioService.salvar(usuario);
     * }
     * 
     * @PutMapping("/{id}")
     * public Usuario atualizar(@PathVariable String id, @RequestBody Usuario
     * usuario) {
     * return usuarioService.atualizar(id, usuario);
     * }
     * 
     * @DeleteMapping("/{id}")
     * public void deletar(@PathVariable String id) {
     * usuarioService.deletar(id);
     * }
     */

    @PostMapping
    public UsuarioResponseDTO salvar(@RequestBody @Valid UsuarioRequestDTO dto) {
        return usuarioService.salvar(dto);
    }

    @GetMapping
    public List<UsuarioResponseDTO> listar() {
        return usuarioService.listar();
    }

    @PutMapping("/{id}")
    public UsuarioResponseDTO atualizar(@PathVariable String id, @RequestBody @Valid UpdateUsuarioDTO dto) {

        return usuarioService.atualizar(id, dto);
    }

    @DeleteMapping("/{id}")
    public void deletar(@PathVariable String id) {
        usuarioService.deletar(id);
    }

    @PatchMapping("/{id}")
    public UsuarioResponseDTO atualizarParcial(
            @PathVariable String id,
            @RequestBody @Valid UsuarioPatchDTO dto) {

        return usuarioService.atualizarParcial(id, dto);
    }
}
