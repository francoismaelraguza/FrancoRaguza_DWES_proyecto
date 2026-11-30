package com.web.francoraguza_dwes_proyecto.service;

import com.web.francoraguza_dwes_proyecto.dto.BattleDTO;
import com.web.francoraguza_dwes_proyecto.dto.PokemonDTO;
import com.web.francoraguza_dwes_proyecto.exeption.BattleNotFound;
import com.web.francoraguza_dwes_proyecto.exeption.PokemonNotFound;
import com.web.francoraguza_dwes_proyecto.mapper.BattleMapper;
import com.web.francoraguza_dwes_proyecto.mapper.PokemonMapper;
import com.web.francoraguza_dwes_proyecto.model.*;
import com.web.francoraguza_dwes_proyecto.repository.BattleRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
public class BattleServiceImpl implements BattleService {
    PokemonService pokemonService;
    BattleRepository battleRepository;

    public BattleServiceImpl(BattleRepository battleRepository, PokemonService pokemonService) {
        this.battleRepository = battleRepository;
        this.pokemonService = pokemonService;
    }

    @Override
    public BattleDTO iniciarBatalla(String name) {
        Battle battle = new Battle();
        Pokemon pokemon = movesAlAzar(PokemonMapper.toPokemon(pokemonService.buscarPorNombre(name)));
        Pokemon rival = movesAlAzar(rivalAlAzar());
        battle.setPokemonTrainer(pokemon);
        battle.setPokemonRival(rival);
        battle.setHpTrainer((long) statHp(pokemon).getValue());
        battle.setHpRival((long) statHp(rival).getValue());
        battle.setEstado(Estado.EN_CURSO);
        battle.setTime(LocalDateTime.now());
        return BattleMapper.toBattleDTO(battleRepository.save(battle));
    }

    @Override
    public BattleDTO buscarPorId(Long id) {
        Battle battle = battleRepository.findById(id).orElseThrow(() -> new BattleNotFound(id));
        return BattleMapper.toBattleDTO(battle);
    }



    private Pokemon rivalAlAzar(){
        List<Pokemon>pokemonList = PokemonMapper.toPokemonList(pokemonService.listarTodos());
        Pokemon rival = pokemonList.get((int) (Math.random()*(pokemonList.size()-1)));
        return rival;
    }

    private Pokemon movesAlAzar(Pokemon pokemon){
        ArrayList<Move>moves = pokemon.getMoves();
        while (moves.size() > 4){
            moves.remove((int) (Math.random()*(moves.size()-1)));
        }
        pokemon.setMoves(moves);
        return pokemon;
    }

    private Stat statHp(Pokemon pokemon){
        List<Stat> statList = pokemon.getStats();
        Stat hp = new Stat();
        for (Stat stat: statList){
            if(stat.getName().equals("hp")) {
                hp = stat;
            }
        }
        return hp;
    }

}
