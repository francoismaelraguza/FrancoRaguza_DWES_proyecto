package com.web.francoraguza_dwes_proyecto.service;

import com.web.francoraguza_dwes_proyecto.dto.BattleDTO;

public interface BattleService {
    public BattleDTO iniciarBatalla(String name);
    public BattleDTO buscarPorId(Long id);
}
