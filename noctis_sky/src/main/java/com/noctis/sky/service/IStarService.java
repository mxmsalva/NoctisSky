package com.noctis.sky.service;

import com.noctis.sky.dto.StarDTO;
import com.noctis.sky.model.Star;

import java.util.List;
import java.util.Optional;

public interface IStarService {
    List<StarDTO> listStars();
    Optional<StarDTO> findById(Long id);
    List<StarDTO>searchByName(String name);
}
