package com.noctis.sky.controller;

import com.noctis.sky.dto.ConstellationDTO;
import com.noctis.sky.dto.StarDTO;
import com.noctis.sky.service.IConstellationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/constellations")
public class ConstellationController {

    @Autowired
    private IConstellationService constellationService;

    @GetMapping
    public List<ConstellationDTO> listarConstelaciones() {
        return constellationService.listConstellation();
    }

    @GetMapping("/{id}")
    public ResponseEntity<ConstellationDTO> findById(@PathVariable Long id) {
        return constellationService.findByIdConstellation(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/{id}/stars")
    public ResponseEntity<List<StarDTO>> listStarsByConstellation(@PathVariable Long id) {
        List<StarDTO> stars = constellationService.findStarsByConstellationId(id);
        return stars.isEmpty()
                ? ResponseEntity.notFound().build()
                : ResponseEntity.ok(stars);

    }
    @GetMapping("/search")
    public  List<ConstellationDTO> buscarPorNombre(@RequestParam String name){
        return constellationService.searchConstellationsByName(name);
    }



}
