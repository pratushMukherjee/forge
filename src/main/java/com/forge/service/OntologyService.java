package com.forge.service;

import com.forge.model.EntityType;
import com.forge.model.Property;
import com.forge.model.Relationship;
import com.forge.repository.EntityTypeRepository;
import com.forge.repository.PropertyRepository;
import com.forge.repository.RelationshipRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OntologyService {

    private final EntityTypeRepository entityTypeRepository;
    private final PropertyRepository propertyRepository;
    private final RelationshipRepository relationshipRepository;

    public OntologyService(EntityTypeRepository entityTypeRepository,
                          PropertyRepository propertyRepository,
                          RelationshipRepository relationshipRepository) {
        this.entityTypeRepository = entityTypeRepository;
        this.propertyRepository = propertyRepository;
        this.relationshipRepository = relationshipRepository;
    }

    public List<EntityType> findAllTypes() {
        return entityTypeRepository.findAll();
    }

    public EntityType findTypeById(Long id) {
        return entityTypeRepository.findById(id).orElse(null);
    }

    public EntityType createType(EntityType entityType) {
        return entityTypeRepository.save(entityType);
    }

    public Property addProperty(Long entityTypeId, Property property) {
        EntityType et = entityTypeRepository.findById(entityTypeId).orElse(null);
        if (et == null) return null;
        property.setEntityType(et);
        return propertyRepository.save(property);
    }

    public List<Property> getProperties(Long entityTypeId) {
        return propertyRepository.findByEntityTypeId(entityTypeId);
    }

    public List<Relationship> findAllRelationships() {
        return relationshipRepository.findAll();
    }

    public Relationship createRelationship(Relationship relationship) {
        return relationshipRepository.save(relationship);
    }
}
