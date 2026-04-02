package com.forge.controller;

import com.forge.model.DataSource;
import com.forge.service.DataSourceService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/datasources")
public class DataSourceController {

    private final DataSourceService service;

    public DataSourceController(DataSourceService service) {
        this.service = service;
    }

    @GetMapping
    public List<DataSource> list() {
        return service.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> get(@PathVariable Long id) {
        DataSource ds = service.findById(id);
        if (ds == null) return ResponseEntity.notFound().build();
        return ResponseEntity.ok(ds);
    }

    @PostMapping
    public ResponseEntity<DataSource> create(@RequestBody DataSource ds) {
        return ResponseEntity.ok(service.create(ds));
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> update(@PathVariable Long id, @RequestBody DataSource ds) {
        DataSource updated = service.update(id, ds);
        if (updated == null) return ResponseEntity.notFound().build();
        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        if (!service.delete(id)) return ResponseEntity.notFound().build();
        return ResponseEntity.ok(Map.of("detail", "Deleted"));
    }
}
