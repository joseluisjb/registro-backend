package ufps.edu.co.registro.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import ufps.edu.co.registro.dto.RegistroDTO;
import ufps.edu.co.registro.dto.UsuarioResponse;
import ufps.edu.co.registro.exception.CorreoDuplicadoException;
import ufps.edu.co.registro.model.Usuario;
import ufps.edu.co.registro.repository.UsuarioRepository;

@Service
public class UsuarioService {

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    public UsuarioResponse crear(RegistroDTO dto) {
        if (usuarioRepository.existsByEmail(dto.getEmail())) {
            throw new CorreoDuplicadoException(dto.getEmail());
        }

        Usuario usuario = new Usuario();
        usuario.setNombre(dto.getNombre());
        usuario.setEmail(dto.getEmail());
        usuario.setPassword(passwordEncoder.encode(dto.getPassword()));

        Usuario guardado = usuarioRepository.save(usuario);

        return new UsuarioResponse(guardado.getId(), guardado.getNombre(), guardado.getEmail(), "Usuario registrado");
    }
}
