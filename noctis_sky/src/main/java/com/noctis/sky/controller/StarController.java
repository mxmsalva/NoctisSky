package com.noctis.sky.controller;

import com.noctis.sky.dto.StarDTO;
import com.noctis.sky.service.IStarService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/stars")
public class StarController {

    @Autowired
    private IStarService starService;

    @GetMapping
    public List<StarDTO> listarEstrellas() {
        return starService.listStars();
    }

    @GetMapping("/{id}")
    public ResponseEntity<StarDTO> obtenerPorId(@PathVariable Long id) {
        return starService.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/search")
    public List<StarDTO>buscarEstrellaPorNombre(@RequestParam String name){
        return starService.searchByName(name);
    }
}
