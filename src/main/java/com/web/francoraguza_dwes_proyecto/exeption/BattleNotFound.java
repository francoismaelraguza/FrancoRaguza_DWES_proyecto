package com.web.francoraguza_dwes_proyecto.exeption;

public class BattleNotFound extends RuntimeException {
    public BattleNotFound(Long id) {
        super("No existe la batalla con id " + id);
    }
}
