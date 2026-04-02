package com.forge.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "relationships")
public class Relationship {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 100)
    private String name;

    @JsonIgnoreProperties({"properties", "dataSource"})
    @ManyToOne
    @JoinColumn(name = "source_entity_type_id", nullable = false)
    private EntityType sourceEntityType;

    @JsonIgnoreProperties({"properties", "dataSource"})
    @ManyToOne
    @JoinColumn(name = "target_entity_type_id", nullable = false)
    private EntityType targetEntityType;

    @Column(nullable = false, length = 20)
    private String cardinality;

    @Column(name = "created_at")
    private LocalDateTime createdAt = LocalDateTime.now();

    public Relationship() {}

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public EntityType getSourceEntityType() { return sourceEntityType; }
    public void setSourceEntityType(EntityType sourceEntityType) { this.sourceEntityType = sourceEntityType; }
    public EntityType getTargetEntityType() { return targetEntityType; }
    public void setTargetEntityType(EntityType targetEntityType) { this.targetEntityType = targetEntityType; }
    public String getCardinality() { return cardinality; }
    public void setCardinality(String cardinality) { this.cardinality = cardinality; }
    public LocalDateTime getCreatedAt() { return createdAt; }
}
