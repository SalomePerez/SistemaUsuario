package com.example.service;

import org.springframework.stereotype.Service;
import com.example.model.Usuario;
import com.example.repository.UsuarioRepository;
import com.example.repository.UsuarioRepositoryImp;

@Service
public class UsuarioService {

    private UsuarioRepository usuarioRepository;

    public UsuarioService(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }

    public String obtenerNombre(Long id) {
        Usuario usuario = usuarioRepository.buscarPorId(id)
            .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));

        return usuario.getNombre();
    }
}

