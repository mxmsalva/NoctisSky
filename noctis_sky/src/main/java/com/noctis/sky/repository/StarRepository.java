package com.noctis.sky.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.noctis.sky.model.Star;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface StarRepository extends JpaRepository<Star, Long> {

    @Query("SELECT s FROM Star s " +
            "WHERE LOWER(s.englishName) LIKE LOWER(CONCAT('%', :name, '%')) " +
            "   OR LOWER(s.nativeName) LIKE LOWER(CONCAT('%', :name, '%'))")
    List<Star> searchByName(@Param("name") String name);

    Optional<Star> findByHipId(String hipId);

    List<Star> findByConstellationId(Long constellationId);
}
