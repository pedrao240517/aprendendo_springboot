package com.pedrolucas.aprendendospringboot.infrastructure.exceptions;

public class ConflictException extends RuntimeException {

    public ConflictException(String mensagem) {
        super(mensagem);
    }
    public ConflictException(String mensagem, Throwable  Throwabl) {
        super(mensagem);
    }

}
