package com.example;


import com.example.model.Usuario;
import com.example.repository.UsuarioRepository;
import com.example.repository.UsuarioRepositoryImp;
import com.example.service.UsuarioService;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.mockito.Mockito.when;
import static org.junit.jupiter.api.Assertions.*;

//Lo que hace esta clase es probar el servicio UsuarioService, 
// utilizando Mockito para simular el comportamiento del repositorio UsuarioRepository. 
// Se definen dos pruebas: una para verificar que se obtiene el nombre correcto cuando 
// el usuario existe, y otra para verificar que se lanza una excepción cuando el usuario
// no existe.
// public String obtenerNombre(Long id)


@ExtendWith(MockitoExtension.class)
class UsuarioServiceTest {

    @Mock
    private UsuarioRepository usuarioRepository;

    @InjectMocks
    private UsuarioService usuarioService;

    @Test
    void testObtenerNombre_CuandoUsuarioExiste() {

        Usuario usuario = new Usuario();
        usuario.setId(1L);
        usuario.setNombre("Salome");

        when(usuarioRepository.buscarPorId(1L))
                .thenReturn(Optional.of(usuario));

        String resultado = usuarioService.obtenerNombre(1L);

        assertEquals("Salome", resultado);
    }

    @Test
    void testObtenerNombre_CuandoUsuarioNoExiste() {

        when(usuarioRepository.buscarPorId(1L))
                .thenReturn(Optional.empty());

        assertThrows(RuntimeException.class, () -> {
            usuarioService.obtenerNombre(1L);
        });
    }
}
