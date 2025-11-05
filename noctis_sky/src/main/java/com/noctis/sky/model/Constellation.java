package com.noctis.sky.model;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.Data;
import java.util.List;
@Entity
@Data
public class Constellation {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String constellationId;
    private String englishName;
    private String nativeName;
    private String context;
    @Column(name = "region")
    private String region;

    @OneToMany(mappedBy = "constellation", cascade = CascadeType.ALL)
    @JsonManagedReference
    @JsonIgnore
    private List<Star> stars;


}
