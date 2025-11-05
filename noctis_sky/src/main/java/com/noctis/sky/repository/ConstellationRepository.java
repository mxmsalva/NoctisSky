package com.noctis.sky.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.noctis.sky.model.Constellation;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface ConstellationRepository extends JpaRepository<Constellation, Long> {
    @Query("SELECT c FROM Constellation c " +
            "WHERE LOWER(c.englishName) LIKE LOWER(CONCAT('%', :name, '%')) " +
            "   OR LOWER(c.nativeName) LIKE LOWER(CONCAT('%', :name, '%'))")
    List<Constellation> searchByName(@Param("name") String name);
    Optional<Constellation> findByConstellationId(String constellationId);
}
