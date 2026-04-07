package com.example.mongoapp.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.example.mongoapp.dto.UpdateUsuarioDTO;
import com.example.mongoapp.dto.UsuarioPatchDTO;
import com.example.mongoapp.dto.UsuarioRequestDTO;
import com.example.mongoapp.dto.UsuarioResponseDTO;
import com.example.mongoapp.model.Usuario;
import com.example.mongoapp.repository.UsuarioRepository;

@Service
public class UsuarioService {

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    /*
     * public List<Usuario> listarTodos() {
     * return usuarioRepository.findAll();
     * }
     * 
     * public Optional<Usuario> buscarPorId(String id) {
     * return usuarioRepository.findById(id);
     * }
     * 
     * public Usuario salvar(Usuario usuario) {
     * return usuarioRepository.save(usuario);
     * }
     * 
     * public Usuario atualizar(String id, Usuario usuarioAtualizado) {
     * Optional<Usuario> usuarioExistente = usuarioRepository.findById(id);
     * if (usuarioExistente.isPresent()) {
     * Usuario usuario = usuarioExistente.get();
     * usuario.setNome(usuarioAtualizado.getNome());
     * usuario.setEmail(usuarioAtualizado.getEmail());
     * return usuarioRepository.save(usuario);
     * } else {
     * throw new RuntimeException("Usuário não encontrado com ID: " + id);
     * }
     * }
     * 
     * public void deletar(String id) {
     * usuarioRepository.deleteById(id);
     * }
     */
    public UsuarioResponseDTO salvar(UsuarioRequestDTO dto) {

        Usuario usuario = new Usuario();
        usuario.setNome(dto.getNome());
        usuario.setEmail(dto.getEmail());
        // CRIPTOGRAFIA AQUI
        String senhaCriptografada = passwordEncoder.encode(dto.getSenha());
        usuario.setSenha(senhaCriptografada);
        // usuario.setSenha(dto.getSenha());
        usuario.setTelefone(dto.getTelefone());
        usuario.setEndereco(dto.getEndereco());

        Usuario salvo = usuarioRepository.save(usuario);

        return toResponseDTO(salvo);
    }

    public List<UsuarioResponseDTO> listar() {
        return usuarioRepository.findAll()
                .stream()
                .map(this::toResponseDTO)
                .collect(Collectors.toList());
    }

    private UsuarioResponseDTO toResponseDTO(Usuario usuario) {
        UsuarioResponseDTO dto = new UsuarioResponseDTO();
        dto.setId(usuario.getId());
        dto.setNome(usuario.getNome());
        dto.setEmail(usuario.getEmail());
        dto.setTelefone(usuario.getTelefone());
        return dto;
    }

    public UsuarioResponseDTO atualizar(String id, UpdateUsuarioDTO dto) {

        Usuario usuario = usuarioRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Usuário não encontrado"));

        usuario.setNome(dto.getNome());
        usuario.setEmail(dto.getEmail());
        usuario.setTelefone(dto.getTelefone());
        usuario.setEndereco(dto.getEndereco());

        Usuario atualizado = usuarioRepository.save(usuario);

        return toResponseDTO(atualizado);
    }

    public void deletar(String id) {

        Usuario usuario = usuarioRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Usuário não encontrado"));

        usuarioRepository.delete(usuario);
    }

    public UsuarioResponseDTO atualizarParcial(String id, UsuarioPatchDTO dto) {

        Usuario usuario = usuarioRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Usuário não encontrado"));

        if (dto.getNome() != null) {
            usuario.setNome(dto.getNome());
        }

        if (dto.getEmail() != null) {
            usuario.setEmail(dto.getEmail());
        }

        if (dto.getTelefone() != null) {
            usuario.setTelefone(dto.getTelefone());
        }

        if (dto.getEndereco() != null) {
            usuario.setEndereco(dto.getEndereco());
        }

        Usuario atualizado = usuarioRepository.save(usuario);

        return toResponseDTO(atualizado);
    }
}
