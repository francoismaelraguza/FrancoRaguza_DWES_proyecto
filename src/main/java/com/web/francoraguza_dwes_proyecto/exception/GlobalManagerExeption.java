package com.web.francoraguza_dwes_proyecto.exception;

import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class GlobalManagerExeption {
    @ExceptionHandler(PokemonNotFound.class)
    public String pokemonNotFound(PokemonNotFound ex, Model model){
        model.addAttribute("error" ,ex.getMessage());
        return "notfound";
    }
    @ExceptionHandler(EmptyExeption.class)
    public String emptyExeption(EmptyExeption ex, Model model){
        model.addAttribute("error" ,ex.getMessage());
        return "notfound";
    }


    @ExceptionHandler(BattleNotFound.class)
    public String battleNotFound(BattleNotFound ex, Model model) {
        model.addAttribute("error", ex.getMessage());
        return "battleNotFound";
    }

    @ExceptionHandler(PokemonNotSelected.class)
    public String pokemonEmpty(PokemonNotSelected ex, Model model) {
        model.addAttribute("error", ex.getMessage());
        return "notSelected";
    }

}
