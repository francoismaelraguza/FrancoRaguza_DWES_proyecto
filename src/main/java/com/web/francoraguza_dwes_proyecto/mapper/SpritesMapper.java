package com.web.francoraguza_dwes_proyecto.mapper;

import com.web.francoraguza_dwes_proyecto.dto.SpritesDTO;
import com.web.francoraguza_dwes_proyecto.model.Sprites;

public final class SpritesMapper {
    private SpritesMapper() {}

    public static SpritesDTO toSpritesDTO(Sprites s) {
        SpritesDTO dto = new SpritesDTO();
        dto.setFront_default(s.getFront_default());
        dto.setBack_default(s.getBack_default());
        dto.setFront_shiny(s.getFront_shiny());
        dto.setBack_shiny(s.getBack_shiny());
        return dto;
    }

    public static Sprites toSprites(SpritesDTO d) {
        return new Sprites(d.getFront_default(), d.getBack_default(),
                d.getFront_shiny(), d.getBack_shiny());
    }
}
