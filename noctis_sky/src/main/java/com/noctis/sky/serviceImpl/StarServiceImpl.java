package com.noctis.sky.serviceImpl;

import com.noctis.sky.dto.StarDTO;
import com.noctis.sky.model.Star;
import com.noctis.sky.repository.StarRepository;
import com.noctis.sky.service.IStarService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class StarServiceImpl implements IStarService {

    @Autowired
    private StarRepository starRepository;

    @Override
    public List<StarDTO> listStars() {
        return starRepository.findAll()
                .stream()
                .map(StarDTO::new)
                .toList();
    }

    @Override
    public Optional<StarDTO> findById(Long id) {
        return starRepository.findById(id)
                .map(StarDTO::new);
    }

    @Override
    public List<StarDTO>searchByName(String name){
        return starRepository.searchByName(name)
                .stream()
                .map(StarDTO::new)
                .toList();
    }
}
