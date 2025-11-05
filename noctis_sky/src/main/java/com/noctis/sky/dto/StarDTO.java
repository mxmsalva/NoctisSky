package com.noctis.sky.dto;
import com.noctis.sky.model.Star;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class StarDTO {
    private Long id;
    private String hipId;
    private String englishName;
    private String nativeName;
    private Long constellationId;

    public StarDTO(Star s) {
        this.id = s.getId();
        this.hipId = s.getHipId();
        this.englishName = s.getEnglishName();
        this.nativeName = s.getNativeName();
        if (s.getConstellation() != null) {
            this.constellationId = s.getConstellation().getId();
        }
    }


}
