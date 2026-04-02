# Forge - Project Plan

## Overview
Enterprise data ontology engine inspired by Palantir Foundry. Manages entity types, properties, relationships, transformation pipelines, and data lineage.

## Architecture Decisions
- **Spring Boot 3.2**: Production-grade Java framework matching Palantir's JVM ecosystem
- **H2 Database**: In-memory for dev/test, seamless switch to PostgreSQL for production
- **JWT Authentication**: Stateless auth via Spring Security filter chain
- **DAG-based Lineage**: BFS/DFS graph traversal for data lineage with cycle detection

## Data Model
- DataSources: External data connections (DB, API, File)
- EntityTypes: Ontology types with typed Properties
- Relationships: Directed edges between entity types with cardinality
- Pipelines: Configurable transformation pipelines with ordered TransformSteps

## Key Algorithms
1. **BFS/DFS Graph Traversal** (LineageService): Finds all upstream/downstream dependencies
2. **Cycle Detection** (LineageService): DFS-based cycle detection in the ontology DAG
3. **Priority Queue Execution** (PipelineService): Steps processed in order via PriorityQueue
4. **C++ Graph Engine** (native/): High-performance BFS, DFS, Dijkstra, topological sort
