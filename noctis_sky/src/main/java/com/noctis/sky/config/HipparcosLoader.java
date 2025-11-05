/* package com.noctis.sky.config;

import com.noctis.sky.model.Constellation;
import com.noctis.sky.repository.ConstellationRepository;
import com.noctis.sky.repository.StarRepository;
import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import java.io.BufferedReader;
import java.io.FileReader;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Component
@Order(2)
@RequiredArgsConstructor
public class HipparcosLoader {

    private final ConstellationRepository constellationRepository;
    private final StarRepository starRepository;

    @PostConstruct
    public void loadHipData() {
        // 🔹 Cargar declinaciones desde el catálogo Hipparcos
        Map<String, Double> declinations = loadHipDeclinations();

        // 🔹 Obtener todas las constelaciones de la base de datos
        List<Constellation> constellations = constellationRepository.findAll();

        int northernCount = 0;
        int southernCount = 0;
        int equatorialCount = 0;
        int unknownCount = 0;

        for (Constellation c : constellations) {
            double avgDec = calculateAverageDeclination(c.getId(), declinations);

            // Si no hay suficientes estrellas válidas
            if (Double.isNaN(avgDec)) {
                c.setRegion("unknown");
                unknownCount++;
            } else {
                String region = determineRegion(avgDec);
                c.setRegion(region);

                switch (region) {
                    case "northern" -> northernCount++;
                    case "southern" -> southernCount++;
                    case "equatorial" -> equatorialCount++;
                }
            }

            constellationRepository.save(c);
            System.out.printf("%-15s → %-11s (avgDec = %.2f°)%n",
                    c.getEnglishName(), c.getRegion(), avgDec);
        }

        System.out.println("\n✅ Clasificación de hemisferios completada.");
        System.out.printf("  Northern: %d%n", northernCount);
        System.out.printf("  Southern: %d%n", southernCount);
        System.out.printf("  Equatorial: %d%n", equatorialCount);
        System.out.printf("  Unknown: %d%n", unknownCount);
    }

    // 🔹 Carga de declinaciones desde el catálogo Hipparcos
    private Map<String, Double> loadHipDeclinations() {
        Map<String, Double> map = new HashMap<>();

        try (BufferedReader br = new BufferedReader(new FileReader("src/main/resources/dataset/asu.tsv"))) {
            String line;

            // Buscar encabezado "HIP;" para saltar hasta los datos
            while ((line = br.readLine()) != null && !line.startsWith("HIP;")) {}

            while ((line = br.readLine()) != null) {
                String[] parts = line.split(";");
                if (parts.length < 3) continue;

                // 🧹 Saltar líneas inválidas o de unidades
                if (parts[0].isBlank() || parts[1].equalsIgnoreCase("deg") || parts[2].equalsIgnoreCase("deg"))
                    continue;

                String hipId = "HIP " + parts[0].trim();
                try {
                    double dec = Double.parseDouble(parts[2].trim().replace("+", ""));
                    map.put(hipId, dec);

                    // Mostrar las primeras 5 para revisión
                    if (map.size() <= 5)
                        System.out.println(hipId + " → DEC: " + dec);
                } catch (NumberFormatException ignored) {
                    // saltar líneas con datos corruptos
                }
            }

            System.out.println("✅ " + map.size() + " declinaciones cargadas desde Hipparcos.");
        } catch (Exception e) {
            System.err.println("❌ Error leyendo asu.tsv: " + e.getMessage());
        }

        return map;
    }

    // 🔹 Cálculo del promedio de declinación de una constelación
    private double calculateAverageDeclination(Long constellationId, Map<String, Double> decMap) {
        var stars = starRepository.findByConstellationId(constellationId);
        double sum = 0;
        int count = 0;

        for (var s : stars) {
            if (decMap.containsKey(s.getHipId())) {
                sum += decMap.get(s.getHipId());
                count++;
            }
        }

        // Si hay menos de 3 estrellas válidas, se considera insuficiente
        if (count < 1) return Double.NaN;

        return sum / count;
    }

    // 🔹 Determinar hemisferio según declinación media
    private String determineRegion(double avgDec) {
        if (avgDec > 15) return "northern";
        if (avgDec < -15) return "southern";
        return "equatorial";
    }
}
*/