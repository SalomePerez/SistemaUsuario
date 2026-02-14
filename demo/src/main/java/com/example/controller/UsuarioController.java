package com.example.controller;

import org.springframework.web.bind.annotation.*;
import com.example.service.UsuarioService;
import com.example.model.Usuario;

@RestController
@RequestMapping("/usuarios")
public class UsuarioController {

    private final UsuarioService usuarioService;

    public UsuarioController(UsuarioService usuarioService) {
        this.usuarioService = usuarioService;
    }

    @GetMapping("/{id}")
    public String obtenerNombre(@PathVariable Long id) {
        return usuarioService.obtenerNombre(id);
    }
}
