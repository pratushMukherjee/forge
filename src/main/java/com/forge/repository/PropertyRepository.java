package com.forge.repository;

import com.forge.model.Property;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface PropertyRepository extends JpaRepository<Property, Long> {
    List<Property> findByEntityTypeId(Long entityTypeId);
}
