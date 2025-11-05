package com.noctis.sky.service;

import com.noctis.sky.dto.ConstellationDTO;
import com.noctis.sky.dto.StarDTO;

import java.util.List;
import java.util.Optional;

public interface IConstellationService {
    List<ConstellationDTO> listConstellation();
    Optional<ConstellationDTO>findByIdConstellation(Long id);
    List<StarDTO> findStarsByConstellationId(Long id);
    List<ConstellationDTO> searchConstellationsByName(String name);

}
