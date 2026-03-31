package com.br.exception;

// Exceção usada quando o registro não for encontrado
public class ResourceNotFoundException extends RuntimeException {

    // Construtor da exceção
    public ResourceNotFoundException(String mensagem) {
        super(mensagem);
    }
}