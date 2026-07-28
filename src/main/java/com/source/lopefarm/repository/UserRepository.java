package com.source.lopefarm.repository;

import com.source.lopefarm.Entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Integer> {
    List<User> findByFarmId(Integer farmId);
    Optional<User> findByEmail(String email);
    boolean existsByEmail(String email);
}
