package com.forge.repository;

import com.forge.model.TransformStep;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface TransformStepRepository extends JpaRepository<TransformStep, Long> {
    List<TransformStep> findByPipelineIdOrderByStepOrder(Long pipelineId);
}
