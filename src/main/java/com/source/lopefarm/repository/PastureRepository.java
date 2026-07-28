package com.source.lopefarm.repository;

import com.source.lopefarm.Entity.Pasture;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PastureRepository extends JpaRepository<Pasture, Integer> {
    List<Pasture> findByFarmId(Integer farmId);
}
