package com.pokemon.exception;

public class InvalidBattleException extends RuntimeException {
    public InvalidBattleException(String message) {
        super(message);
    }
}
