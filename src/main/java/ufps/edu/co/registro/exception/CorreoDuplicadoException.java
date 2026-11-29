package ufps.edu.co.registro.exception;

public class CorreoDuplicadoException extends RuntimeException {
    public CorreoDuplicadoException(String email) {
        super("El correo ya está registrado: " + email);
    }
}
