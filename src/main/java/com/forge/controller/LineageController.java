package com.forge.controller;

import com.forge.service.LineageService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/ontology/lineage")
public class LineageController {

    private final LineageService service;

    public LineageController(LineageService service) {
        this.service = service;
    }

    @GetMapping("/{entityTypeId}")
    public ResponseEntity<?> getLineage(@PathVariable Long entityTypeId) {
        Map<String, Object> graph = service.getLineageGraph(entityTypeId);
        if (graph == null) return ResponseEntity.notFound().build();
        return ResponseEntity.ok(graph);
    }
}
