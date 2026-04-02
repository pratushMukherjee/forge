package com.forge.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;

@Entity
@Table(name = "transform_steps", uniqueConstraints = @UniqueConstraint(columnNames = {"pipeline_id", "step_order"}))
public class TransformStep {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @JsonIgnore
    @ManyToOne
    @JoinColumn(name = "pipeline_id", nullable = false)
    private Pipeline pipeline;

    @Column(name = "step_order", nullable = false)
    private int stepOrder;

    @Column(nullable = false, length = 50)
    private String operation;

    @Column(columnDefinition = "TEXT", nullable = false)
    private String config;

    public TransformStep() {}

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Pipeline getPipeline() { return pipeline; }
    public void setPipeline(Pipeline pipeline) { this.pipeline = pipeline; }
    public int getStepOrder() { return stepOrder; }
    public void setStepOrder(int stepOrder) { this.stepOrder = stepOrder; }
    public String getOperation() { return operation; }
    public void setOperation(String operation) { this.operation = operation; }
    public String getConfig() { return config; }
    public void setConfig(String config) { this.config = config; }
}
