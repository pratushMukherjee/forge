package com.forge.repository;

import com.forge.model.EntityType;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface EntityTypeRepository extends JpaRepository<EntityType, Long> {
    Optional<EntityType> findByName(String name);
}
