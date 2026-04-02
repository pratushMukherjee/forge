package com.forge.controller;

import com.forge.model.EntityType;
import com.forge.model.Property;
import com.forge.model.Relationship;
import com.forge.service.OntologyService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/ontology")
public class OntologyController {

    private final OntologyService service;

    public OntologyController(OntologyService service) {
        this.service = service;
    }

    @GetMapping("/types")
    public List<EntityType> listTypes() {
        return service.findAllTypes();
    }

    @PostMapping("/types")
    public ResponseEntity<EntityType> createType(@RequestBody EntityType entityType) {
        return ResponseEntity.ok(service.createType(entityType));
    }

    @GetMapping("/types/{id}")
    public ResponseEntity<?> getType(@PathVariable Long id) {
        EntityType et = service.findTypeById(id);
        if (et == null) return ResponseEntity.notFound().build();
        return ResponseEntity.ok(et);
    }

    @PostMapping("/types/{id}/properties")
    public ResponseEntity<?> addProperty(@PathVariable Long id, @RequestBody Property property) {
        Property p = service.addProperty(id, property);
        if (p == null) return ResponseEntity.notFound().build();
        return ResponseEntity.ok(p);
    }

    @GetMapping("/types/{id}/properties")
    public List<Property> getProperties(@PathVariable Long id) {
        return service.getProperties(id);
    }

    @GetMapping("/relationships")
    public List<Relationship> listRelationships() {
        return service.findAllRelationships();
    }

    @PostMapping("/relationships")
    public ResponseEntity<Relationship> createRelationship(@RequestBody Relationship relationship) {
        return ResponseEntity.ok(service.createRelationship(relationship));
    }
}
