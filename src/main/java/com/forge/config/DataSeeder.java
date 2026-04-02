package com.forge.config;

import com.forge.model.*;
import com.forge.repository.*;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class DataSeeder implements CommandLineRunner {

    private final UserRepository userRepo;
    private final DataSourceRepository dsRepo;
    private final EntityTypeRepository etRepo;
    private final PropertyRepository propRepo;
    private final RelationshipRepository relRepo;
    private final PipelineRepository pipeRepo;
    private final TransformStepRepository stepRepo;
    private final PasswordEncoder passwordEncoder;

    public DataSeeder(UserRepository userRepo, DataSourceRepository dsRepo, EntityTypeRepository etRepo,
                     PropertyRepository propRepo, RelationshipRepository relRepo,
                     PipelineRepository pipeRepo, TransformStepRepository stepRepo,
                     PasswordEncoder passwordEncoder) {
        this.userRepo = userRepo;
        this.dsRepo = dsRepo;
        this.etRepo = etRepo;
        this.propRepo = propRepo;
        this.relRepo = relRepo;
        this.pipeRepo = pipeRepo;
        this.stepRepo = stepRepo;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void run(String... args) {
        if (userRepo.count() > 0) return;

        // Users
        userRepo.save(new User("admin", passwordEncoder.encode("admin"), "ADMIN"));
        userRepo.save(new User("user", passwordEncoder.encode("user"), "USER"));

        // Data Sources
        DataSource ds1 = new DataSource();
        ds1.setName("Operations Database");
        ds1.setSourceType("DATABASE");
        ds1.setConnectionConfig("{\"type\":\"postgresql\",\"host\":\"db.internal\",\"port\":5432}");
        dsRepo.save(ds1);

        DataSource ds2 = new DataSource();
        ds2.setName("External API Feed");
        ds2.setSourceType("API");
        ds2.setConnectionConfig("{\"url\":\"https://api.partner.com/v2\",\"auth\":\"oauth2\"}");
        dsRepo.save(ds2);

        DataSource ds3 = new DataSource();
        ds3.setName("CSV Import");
        ds3.setSourceType("FILE");
        ds3.setConnectionConfig("{\"path\":\"/data/imports/\",\"format\":\"csv\"}");
        dsRepo.save(ds3);

        // Entity Types
        EntityType person = new EntityType();
        person.setName("Person");
        person.setDescription("Individuals in the system");
        person.setDataSource(ds1);
        etRepo.save(person);

        EntityType org = new EntityType();
        org.setName("Organization");
        org.setDescription("Companies and institutions");
        org.setDataSource(ds1);
        etRepo.save(org);

        EntityType txn = new EntityType();
        txn.setName("Transaction");
        txn.setDescription("Financial or operational transactions");
        txn.setDataSource(ds2);
        etRepo.save(txn);

        EntityType event = new EntityType();
        event.setName("Event");
        event.setDescription("Temporal events and incidents");
        event.setDataSource(ds2);
        etRepo.save(event);

        EntityType location = new EntityType();
        location.setName("Location");
        location.setDescription("Geographic locations");
        location.setDataSource(ds3);
        etRepo.save(location);

        // Properties
        addProp(person, "full_name", "STRING", true, true);
        addProp(person, "email", "STRING", false, true);
        addProp(person, "date_of_birth", "TIMESTAMP", false, false);
        addProp(org, "name", "STRING", true, true);
        addProp(org, "industry", "STRING", false, true);
        addProp(org, "employee_count", "INTEGER", false, false);
        addProp(txn, "amount", "DECIMAL", true, false);
        addProp(txn, "currency", "STRING", true, false);
        addProp(txn, "timestamp", "TIMESTAMP", true, true);
        addProp(event, "title", "STRING", true, true);
        addProp(event, "occurred_at", "TIMESTAMP", true, true);
        addProp(location, "latitude", "DECIMAL", true, false);
        addProp(location, "longitude", "DECIMAL", true, false);
        addProp(location, "country", "STRING", false, true);

        // Relationships
        addRel("WORKS_AT", person, org, "MANY_TO_MANY");
        addRel("INITIATED", person, txn, "ONE_TO_MANY");
        addRel("RECEIVED_BY", txn, org, "MANY_TO_ONE");
        addRel("LOCATED_AT", org, location, "MANY_TO_ONE");
        addRel("ATTENDED", person, event, "MANY_TO_MANY");
        addRel("OCCURRED_AT", event, location, "MANY_TO_ONE");

        // Pipelines
        Pipeline p1 = new Pipeline();
        p1.setName("Person-Transaction Enrichment");
        p1.setDescription("Enrich person records with transaction data");
        p1.setSourceEntityType(person);
        p1.setTargetEntityType(txn);
        p1.setStatus("ACTIVE");
        pipeRepo.save(p1);

        addStep(p1, 1, "FILTER", "{\"condition\":\"amount > 1000\"}");
        addStep(p1, 2, "MAP", "{\"fields\":[\"full_name\",\"amount\",\"currency\"]}");
        addStep(p1, 3, "AGGREGATE", "{\"group_by\":\"full_name\",\"agg\":\"SUM(amount)\"}");

        Pipeline p2 = new Pipeline();
        p2.setName("Organization Location Join");
        p2.setDescription("Join organizations with location data");
        p2.setSourceEntityType(org);
        p2.setTargetEntityType(location);
        p2.setStatus("DRAFT");
        pipeRepo.save(p2);

        addStep(p2, 1, "JOIN", "{\"on\":\"location_id\",\"type\":\"INNER\"}");
        addStep(p2, 2, "ENRICH", "{\"source\":\"geocoding_api\",\"field\":\"country\"}");
    }

    private void addProp(EntityType et, String name, String dataType, boolean required, boolean indexed) {
        Property p = new Property();
        p.setEntityType(et);
        p.setName(name);
        p.setDataType(dataType);
        p.setRequired(required);
        p.setIndexed(indexed);
        propRepo.save(p);
    }

    private void addRel(String name, EntityType source, EntityType target, String cardinality) {
        Relationship r = new Relationship();
        r.setName(name);
        r.setSourceEntityType(source);
        r.setTargetEntityType(target);
        r.setCardinality(cardinality);
        relRepo.save(r);
    }

    private void addStep(Pipeline p, int order, String op, String config) {
        TransformStep s = new TransformStep();
        s.setPipeline(p);
        s.setStepOrder(order);
        s.setOperation(op);
        s.setConfig(config);
        stepRepo.save(s);
    }
}
