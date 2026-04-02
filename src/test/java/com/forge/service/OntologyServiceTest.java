package com.forge.service;

import com.forge.model.EntityType;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@ActiveProfiles("test")
class OntologyServiceTest {

    @Autowired private OntologyService ontologyService;

    @Test
    void findAllTypesReturnsSeededData() {
        var types = ontologyService.findAllTypes();
        assertEquals(5, types.size());
    }

    @Test
    void findTypeByIdReturnsCorrectType() {
        var type = ontologyService.findTypeById(1L);
        assertNotNull(type);
        assertEquals("Person", type.getName());
    }

    @Test
    void getPropertiesForEntityType() {
        var props = ontologyService.getProperties(1L);
        assertFalse(props.isEmpty());
        assertTrue(props.stream().anyMatch(p -> p.getName().equals("full_name")));
    }
}
