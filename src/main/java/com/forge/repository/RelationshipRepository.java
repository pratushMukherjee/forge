package com.forge.repository;

import com.forge.model.Relationship;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface RelationshipRepository extends JpaRepository<Relationship, Long> {
    List<Relationship> findBySourceEntityTypeId(Long sourceId);
    List<Relationship> findByTargetEntityTypeId(Long targetId);
}
