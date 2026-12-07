package com.web.francoraguza_dwes_proyecto.controller;

import com.web.francoraguza_dwes_proyecto.dto.TrainerDTO;
import com.web.francoraguza_dwes_proyecto.service.BattleService;
import com.web.francoraguza_dwes_proyecto.service.PokemonService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class PokemonController {
    PokemonService pokemonService;
    BattleService battleService;

    public PokemonController(PokemonService pokemonService, BattleService battleService) {
        this.pokemonService = pokemonService;
        this.battleService = battleService;
    }

    @GetMapping("/")
    public String inicio(Model model) {
        model.addAttribute("trainer", new TrainerDTO());
        return "index";
    }

    @PostMapping("/login")
    public String enviarUsuario(@Valid @ModelAttribute("trainer") TrainerDTO trainer, BindingResult errores){
        if (errores.hasErrors()){
            return "index";
        }
        return "redirect:/pokemons";
    }

    @GetMapping("/pokemons")
    public String pokeLista(Model model){
        model.addAttribute("listaPokemon", pokemonService.listarTodos());
        return "pokemon";
    }

    @GetMapping("/pokemons/{id}")
    public String detallePokemon(@PathVariable Long id, Model model){
        model.addAttribute("pokemon", pokemonService.buscarPorId(id));
        return "detallePokemon";
    }

    @GetMapping("/notfound")
    public String notfound(){
        return "notfound";
    }


}
