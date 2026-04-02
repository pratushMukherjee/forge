package com.forge.service;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@ActiveProfiles("test")
class PipelineServiceTest {

    @Autowired private PipelineService pipelineService;

    @Test
    void findAllReturnsSeededPipelines() {
        var pipelines = pipelineService.findAll();
        assertEquals(2, pipelines.size());
    }

    @Test
    void executePipelineReturnsCompletedStatus() {
        Map<String, Object> result = pipelineService.execute(1L);
        assertNotNull(result);
        assertEquals("COMPLETED", result.get("status"));
        assertEquals(3, result.get("steps_executed"));
    }
}
