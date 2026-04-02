package com.forge.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "pipelines")
public class Pipeline {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 100)
    private String name;

    @Column(columnDefinition = "TEXT")
    private String description;

    @ManyToOne
    @JoinColumn(name = "source_entity_type_id")
    private EntityType sourceEntityType;

    @ManyToOne
    @JoinColumn(name = "target_entity_type_id")
    private EntityType targetEntityType;

    @Column(length = 20)
    private String status = "DRAFT";

    @Column(name = "last_run_at")
    private LocalDateTime lastRunAt;

    @OneToMany(mappedBy = "pipeline", cascade = CascadeType.ALL, orphanRemoval = true)
    @OrderBy("stepOrder")
    private List<TransformStep> steps = new ArrayList<>();

    @Column(name = "created_at")
    private LocalDateTime createdAt = LocalDateTime.now();

    public Pipeline() {}

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public EntityType getSourceEntityType() { return sourceEntityType; }
    public void setSourceEntityType(EntityType s) { this.sourceEntityType = s; }
    public EntityType getTargetEntityType() { return targetEntityType; }
    public void setTargetEntityType(EntityType t) { this.targetEntityType = t; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public LocalDateTime getLastRunAt() { return lastRunAt; }
    public void setLastRunAt(LocalDateTime lastRunAt) { this.lastRunAt = lastRunAt; }
    public List<TransformStep> getSteps() { return steps; }
    public void setSteps(List<TransformStep> steps) { this.steps = steps; }
    public LocalDateTime getCreatedAt() { return createdAt; }
}
