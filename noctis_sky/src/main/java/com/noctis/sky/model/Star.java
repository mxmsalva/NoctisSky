package com.noctis.sky.model;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class Star {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String hipId;
    private String englishName;
    private String nativeName;

    @ManyToOne
    @JoinColumn(name = "constellation_id")
    @JsonIgnoreProperties("stars")
    private Constellation constellation;


}
