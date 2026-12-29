package org.example.javaprojectpizza.exception;

public class PasswordMismatchException extends RuntimeException {
    public PasswordMismatchException() {
        super("Heslá sa nezhodujú");
    }
}
