/*
package com.noctis.sky.config;


import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.noctis.sky.model.Constellation;
import com.noctis.sky.model.Star;
import com.noctis.sky.repository.ConstellationRepository;
import com.noctis.sky.repository.StarRepository;
import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import java.io.File;
import java.util.Optional;

@Component
@Order(1)
@RequiredArgsConstructor
public class DataLoader {

    private final ConstellationRepository constellationRepo;
    private final StarRepository starRepo;

    @PostConstruct
    public void loadData() {

        try {
            // 1️⃣ Cargar el archivo JSON principal
            File file = new File("src/main/resources/dataset/index.json");
            ObjectMapper mapper = new ObjectMapper();
            JsonNode root = mapper.readTree(file);

            // 2️⃣ Obtener los nodos principales
            JsonNode constellations = root.path("constellations");
            JsonNode commonNames = root.path("common_names");

            // 3️⃣ Recorrer todas las constelaciones
            for (JsonNode node : constellations) {

                // Crear la constelación
                Constellation c = new Constellation();
                c.setConstellationId(node.path("id").asText());
                c.setEnglishName(node.path("common_name").path("english").asText());
                c.setNativeName(node.path("common_name").path("native").asText());
                c.setContext(node.path("common_name").path("context").asText());
                constellationRepo.save(c);

                // 4️⃣ Recorrer las "lines" (las estrellas HIP que la forman)
                JsonNode lines = node.path("lines");

                for (JsonNode line : lines) {
                    for (JsonNode hip : line) {
                        String hipId = "HIP " + hip.asText();

                        // Buscar datos adicionales de la estrella
                        JsonNode starNode = commonNames.path(hipId);

                        String englishName;
                        String nativeName;

                        // ✅ Si existe información en common_names, la usamos
                        if (!starNode.isMissingNode() && starNode.isArray() && starNode.size() > 0) {
                            JsonNode v = starNode.get(0);
                            englishName = v.path("english").asText("");
                            nativeName = v.path("native").asText("");
                        } else {
                            // ⚙️ Si no hay datos, usamos valores por defecto
                            englishName = hipId;
                            nativeName = hipId;
                        }

                        // Verificar si ya existe en la base de datos
                        Optional<Star> existing = starRepo.findByHipId(hipId);

                        if (existing.isEmpty()) {
                            // Si no existe, la creamos
                            Star newStar = new Star();
                            newStar.setHipId(hipId);
                            newStar.setEnglishName(englishName);
                            newStar.setNativeName(nativeName);
                            newStar.setConstellation(c);
                            starRepo.save(newStar);
                        } else {
                            // Si ya existe, la vinculamos a la constelación
                            Star existingStar = existing.get();
                            existingStar.setConstellation(c);
                            starRepo.save(existingStar);
                        }
                    }
                }
            }

            System.out.println("Datos cargados correctamente con estrellas vinculadas a constelaciones (incluyendo HIPs sin nombre).");

        } catch (Exception e) {
            System.err.println(" Error al cargar datos: " + e.getMessage());
        }
    }
}
*/

