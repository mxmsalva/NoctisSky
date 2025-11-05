package com.noctis.sky.serviceImpl;

import com.noctis.sky.dto.ConstellationDTO;
import com.noctis.sky.dto.StarDTO;
import com.noctis.sky.model.Constellation;
import com.noctis.sky.repository.ConstellationRepository;
import com.noctis.sky.service.IConstellationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ConstellationServiceImpl implements IConstellationService {

    @Autowired
    private ConstellationRepository constellationRepository;

    @Override
    public List<ConstellationDTO> listConstellation() {
        return constellationRepository.findAll()
                .stream()
                .map(ConstellationDTO::new)
                .toList();
    }

    @Override
    public Optional<ConstellationDTO> findByIdConstellation(Long id) {
        return constellationRepository.findById(id)
                .map(ConstellationDTO::new);
    }

    @Override
    public List<StarDTO> findStarsByConstellationId(Long id) {
        return constellationRepository.findById(id)
                .map(c -> c.getStars()
                .stream()
                .map(StarDTO::new)
                .toList())
                .orElse(List.of());
    }

    @Override
    public List<ConstellationDTO> searchConstellationsByName(String name) {
        return constellationRepository.searchByName(name)
                .stream()
                .map(ConstellationDTO::new)
                .toList();
    }

}
