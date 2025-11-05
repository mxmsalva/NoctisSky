package com.noctis.sky.dto;
import com.noctis.sky.model.Constellation;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ConstellationDTO {
    private Long id;
    private String constellationId;
    private String englishName;
    private String nativeName;
    private String context;
    private String region;

    public ConstellationDTO(Constellation c) {
        this.id = c.getId();
        this.constellationId = c.getConstellationId();
        this.englishName = c.getEnglishName();
        this.nativeName = c.getNativeName();
        this.context = c.getContext();
        this.region = c.getRegion();
    }
}
