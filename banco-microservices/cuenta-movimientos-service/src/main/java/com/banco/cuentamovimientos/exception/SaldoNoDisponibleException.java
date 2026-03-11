package com.banco.cuentamovimientos.exception;

/**
 * F3: Excepción para saldo insuficiente - "Saldo no disponible"
 */
public class SaldoNoDisponibleException extends RuntimeException {
    public SaldoNoDisponibleException(String message) {
        super(message);
    }
}
