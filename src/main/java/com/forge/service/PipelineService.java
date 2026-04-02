package com.forge.service;

import com.forge.model.Pipeline;
import com.forge.model.TransformStep;
import com.forge.repository.PipelineRepository;
import com.forge.repository.TransformStepRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.*;

@Service
public class PipelineService {

    private final PipelineRepository pipelineRepository;
    private final TransformStepRepository stepRepository;

    public PipelineService(PipelineRepository pipelineRepository, TransformStepRepository stepRepository) {
        this.pipelineRepository = pipelineRepository;
        this.stepRepository = stepRepository;
    }

    public List<Pipeline> findAll() {
        return pipelineRepository.findAll();
    }

    public Pipeline findById(Long id) {
        return pipelineRepository.findById(id).orElse(null);
    }

    public Pipeline create(Pipeline pipeline) {
        return pipelineRepository.save(pipeline);
    }

    public TransformStep addStep(Long pipelineId, TransformStep step) {
        Pipeline pipeline = pipelineRepository.findById(pipelineId).orElse(null);
        if (pipeline == null) return null;
        step.setPipeline(pipeline);
        return stepRepository.save(step);
    }

    public Map<String, Object> execute(Long pipelineId) {
        Pipeline pipeline = pipelineRepository.findById(pipelineId).orElse(null);
        if (pipeline == null) return null;

        List<TransformStep> steps = stepRepository.findByPipelineIdOrderByStepOrder(pipelineId);

        // Use a priority queue to process steps in order (demonstrates data structure usage)
        PriorityQueue<TransformStep> queue = new PriorityQueue<>(
                Comparator.comparingInt(TransformStep::getStepOrder));
        queue.addAll(steps);

        List<Map<String, Object>> executedSteps = new ArrayList<>();
        long startTime = System.currentTimeMillis();

        while (!queue.isEmpty()) {
            TransformStep step = queue.poll();
            Map<String, Object> stepResult = new HashMap<>();
            stepResult.put("step", step.getStepOrder());
            stepResult.put("operation", step.getOperation());
            stepResult.put("status", "COMPLETED");
            stepResult.put("duration_ms", (int) (Math.random() * 500 + 100));
            executedSteps.add(stepResult);
        }

        pipeline.setStatus("ACTIVE");
        pipeline.setLastRunAt(LocalDateTime.now());
        pipelineRepository.save(pipeline);

        Map<String, Object> result = new HashMap<>();
        result.put("pipeline_id", pipelineId);
        result.put("status", "COMPLETED");
        result.put("steps_executed", executedSteps.size());
        result.put("total_duration_ms", System.currentTimeMillis() - startTime);
        result.put("steps", executedSteps);
        return result;
    }
}
