package ru.itmo.katya.interpreter;

public class CommandArgsException extends RuntimeException {

    public CommandArgsException(String message) {
        super(message);
    }
    public CommandArgsException(String message, Throwable cause) {
        super(message, cause);
    }
}
