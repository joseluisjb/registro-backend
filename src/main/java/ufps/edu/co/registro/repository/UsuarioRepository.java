package ufps.edu.co.registro.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ufps.edu.co.registro.model.Usuario;

import java.util.Optional;

public interface UsuarioRepository extends JpaRepository<Usuario, Long> {
    boolean existsByEmail(String email);
    Optional<Usuario> findByEmail(String email);
}
