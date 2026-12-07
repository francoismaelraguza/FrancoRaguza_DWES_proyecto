package com.web.francoraguza_dwes_proyecto.controller;

import com.web.francoraguza_dwes_proyecto.dto.BattleDTO;
import com.web.francoraguza_dwes_proyecto.service.BattleService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class BattleController {
    BattleService battleService;

    public BattleController(BattleService battleService) {
        this.battleService = battleService;
    }

    @PostMapping("/battle")
    public String crear(@RequestParam(value = "pokemon", required = false) String name) {
        BattleDTO battle = battleService.iniciarBatalla(name);
        return "redirect:/battle/" + battle.getId();
    }

    @GetMapping("/battle/{id}")
    public String ver(@PathVariable Long id, Model model) {
        model.addAttribute("battle", battleService.buscarPorId(id));
        return "batalla";
    }
}
