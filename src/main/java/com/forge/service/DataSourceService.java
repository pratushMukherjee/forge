package com.forge.service;

import com.forge.model.DataSource;
import com.forge.repository.DataSourceRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class DataSourceService {

    private final DataSourceRepository repository;

    public DataSourceService(DataSourceRepository repository) {
        this.repository = repository;
    }

    public List<DataSource> findAll() {
        return repository.findAll();
    }

    public DataSource findById(Long id) {
        return repository.findById(id).orElse(null);
    }

    public DataSource create(DataSource dataSource) {
        return repository.save(dataSource);
    }

    public DataSource update(Long id, DataSource updated) {
        DataSource existing = repository.findById(id).orElse(null);
        if (existing == null) return null;
        if (updated.getName() != null) existing.setName(updated.getName());
        if (updated.getSourceType() != null) existing.setSourceType(updated.getSourceType());
        if (updated.getConnectionConfig() != null) existing.setConnectionConfig(updated.getConnectionConfig());
        if (updated.getStatus() != null) existing.setStatus(updated.getStatus());
        existing.setUpdatedAt(LocalDateTime.now());
        return repository.save(existing);
    }

    public boolean delete(Long id) {
        if (!repository.existsById(id)) return false;
        repository.deleteById(id);
        return true;
    }
}
