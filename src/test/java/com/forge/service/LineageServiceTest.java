package com.forge.service;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@ActiveProfiles("test")
class LineageServiceTest {

    @Autowired private LineageService lineageService;

    @Test
    void getLineageGraphReturnsNodesAndEdges() {
        Map<String, Object> graph = lineageService.getLineageGraph(1L);
        assertNotNull(graph);
        List<?> nodes = (List<?>) graph.get("nodes");
        List<?> edges = (List<?>) graph.get("edges");
        assertFalse(nodes.isEmpty());
        assertFalse(edges.isEmpty());
    }

    @Test
    void lineageGraphDetectsNoCycles() {
        Map<String, Object> graph = lineageService.getLineageGraph(1L);
        assertNotNull(graph);
        assertFalse((Boolean) graph.get("has_cycle"));
    }
}
