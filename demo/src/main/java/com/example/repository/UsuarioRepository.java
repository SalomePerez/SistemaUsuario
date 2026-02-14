package com.example.repository;

import org.springframework.stereotype.Repository;
import java.util.Optional;
import com.example.model.Usuario;

@Repository
public interface UsuarioRepository {
    Optional<Usuario> buscarPorId(Long id);
}

