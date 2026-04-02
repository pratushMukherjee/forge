package com.forge.controller;

import com.forge.model.Pipeline;
import com.forge.model.TransformStep;
import com.forge.service.PipelineService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/pipelines")
public class PipelineController {

    private final PipelineService service;

    public PipelineController(PipelineService service) {
        this.service = service;
    }

    @GetMapping
    public List<Pipeline> list() {
        return service.findAll();
    }

    @PostMapping
    public ResponseEntity<Pipeline> create(@RequestBody Pipeline pipeline) {
        return ResponseEntity.ok(service.create(pipeline));
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> get(@PathVariable Long id) {
        Pipeline p = service.findById(id);
        if (p == null) return ResponseEntity.notFound().build();
        return ResponseEntity.ok(p);
    }

    @PostMapping("/{id}/steps")
    public ResponseEntity<?> addStep(@PathVariable Long id, @RequestBody TransformStep step) {
        TransformStep s = service.addStep(id, step);
        if (s == null) return ResponseEntity.notFound().build();
        return ResponseEntity.ok(s);
    }

    @PostMapping("/{id}/execute")
    public ResponseEntity<?> execute(@PathVariable Long id) {
        Map<String, Object> result = service.execute(id);
        if (result == null) return ResponseEntity.notFound().build();
        return ResponseEntity.ok(result);
    }
}
