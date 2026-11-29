package ufps.edu.co.registro.controller;

import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ufps.edu.co.registro.dto.RegistroDTO;
import ufps.edu.co.registro.dto.UsuarioResponse;
import ufps.edu.co.registro.service.UsuarioService;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    @Autowired
    private UsuarioService usuarioService;

    @PostMapping("/register")
    public ResponseEntity<UsuarioResponse> registrar(@Valid @RequestBody RegistroDTO dto) {
        UsuarioResponse nuevo = usuarioService.crear(dto);
        return ResponseEntity.status(201).body(nuevo);
    }
}
