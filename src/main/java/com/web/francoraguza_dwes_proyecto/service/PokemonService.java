package com.web.francoraguza_dwes_proyecto.service;

import com.web.francoraguza_dwes_proyecto.dto.PokemonDTO;

import java.util.List;

public interface PokemonService {
    public List<PokemonDTO> listarTodos();
    public PokemonDTO buscarPorId(Long id);
    public PokemonDTO buscarPorNombre(String name);
}
