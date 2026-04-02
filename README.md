# Forge — Enterprise Data Ontology Engine

Data ontology management platform for entity types, relationships, transformation pipelines, and lineage tracking. Modeled after Palantir Foundry's data integration layer.

## Architecture

```
┌──────────────┐     ┌─────────────────────────────────────────────────┐
│              │     │             Spring Boot Server                   │
│   Client     │────▶│  ┌──────────┐  ┌──────────────┐  ┌──────────┐ │
│   (REST)     │◀────│  │   Auth   │  │  Ontology    │  │ Pipeline │ │
│              │     │  │Controller│  │  Controller   │  │Controller│ │
└──────────────┘     │  └────┬─────┘  └──────┬───────┘  └────┬─────┘ │
                     │       │               │               │       │
                     │  ┌────▼───────────────▼───────────────▼─────┐ │
                     │  │              Service Layer                │ │
                     │  │ AuthService │ OntologyService │ Pipeline │ │
                     │  │ JwtService  │ LineageService  │ Service  │ │
                     │  └──────┬──────────────┬────────────┬───────┘ │
                     │         │              │            │         │
                     │  ┌──────▼──────────────▼────────────▼───────┐ │
                     │  │         Spring Data JPA Repositories     │ │
                     │  └──────────────────┬───────────────────────┘ │
                     │                     │                         │
                     │  ┌──────────────────▼───────────────────────┐ │
                     │  │         H2 Database (dev/test)           │ │
                     │  └──────────────────────────────────────────┘ │
                     └─────────────────────────────────────────────────┘

┌──────────────────────────────────────┐
│      C++ Native Graph Engine         │
│  BFS · DFS · Dijkstra · Topo Sort   │
│  Cycle Detection · Components        │
└──────────────────────────────────────┘
```

## Tech Stack

Java 17 · Spring Boot 3.2 · Spring Security · JWT · Spring Data JPA · H2 · Gradle 8.5 · JUnit 5 · C++17

## Quick Start

```bash
git clone https://github.com/pratushMukherjee/forge.git
cd forge
chmod +x gradlew
./gradlew bootRun
# Server runs at http://localhost:8080
# H2 console at http://localhost:8080/h2-console
```

## API Endpoints

| Method | Endpoint | Description | Auth |
|--------|----------|-------------|------|
| POST | `/api/auth/register` | Register user | No |
| POST | `/api/auth/login` | Login, returns JWT | No |
| GET | `/api/datasources` | List data sources | No |
| POST | `/api/datasources` | Create data source | JWT |
| GET | `/api/datasources/{id}` | Get data source | No |
| PUT | `/api/datasources/{id}` | Update data source | JWT |
| DELETE | `/api/datasources/{id}` | Delete data source | JWT |
| GET | `/api/ontology/types` | List entity types | No |
| POST | `/api/ontology/types` | Create entity type | JWT |
| GET | `/api/ontology/types/{id}` | Get type with properties | No |
| POST | `/api/ontology/types/{id}/properties` | Add property | JWT |
| GET | `/api/ontology/relationships` | List relationships | No |
| POST | `/api/ontology/relationships` | Create relationship | JWT |
| GET | `/api/ontology/lineage/{id}` | Get lineage DAG | No |
| GET | `/api/pipelines` | List pipelines | No |
| POST | `/api/pipelines` | Create pipeline | JWT |
| POST | `/api/pipelines/{id}/steps` | Add transform step | JWT |
| POST | `/api/pipelines/{id}/execute` | Execute pipeline | JWT |

## Seed Data

- 2 users (admin/admin, user/user)
- 3 data sources (PostgreSQL, REST API, CSV)
- 5 entity types (Person, Organization, Transaction, Event, Location)
- 14 properties across entity types
- 6 relationships forming a connected ontology graph
- 2 pipelines with 5 transform steps

## C++ Graph Engine

High-performance native graph analytics in `native/`:

```bash
cd native && mkdir build && cd build
cmake .. && make
./test_graph        # Run 8 unit tests
./graph_engine --input ../data/graph.csv --operation bfs --start 0
```

Operations: `bfs`, `dfs`, `shortest-path`, `cycle-detect`, `topo-sort`, `components`

## Testing

```bash
./gradlew test    # 14 JUnit 5 tests
```

## License

MIT
