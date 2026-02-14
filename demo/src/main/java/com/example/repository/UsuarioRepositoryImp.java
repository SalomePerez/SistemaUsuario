package com.example.repository;

import org.springframework.stereotype.Repository;
import java.util.Optional;
import com.example.model.Usuario;
import com.example.repository.UsuarioRepository;


@Repository
public class UsuarioRepositoryImp implements UsuarioRepository {
    @Override
    public Optional<Usuario> buscarPorId(Long id) {
        Usuario usuario = new Usuario();
        usuario.setId(1L);
        usuario.setNombre("Salome");
        return Optional.of(usuario);
    }
    }