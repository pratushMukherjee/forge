package com.forge.service;

import com.forge.model.EntityType;
import com.forge.model.Relationship;
import com.forge.repository.EntityTypeRepository;
import com.forge.repository.RelationshipRepository;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class LineageService {

    private final EntityTypeRepository entityTypeRepository;
    private final RelationshipRepository relationshipRepository;

    public LineageService(EntityTypeRepository entityTypeRepository, RelationshipRepository relationshipRepository) {
        this.entityTypeRepository = entityTypeRepository;
        this.relationshipRepository = relationshipRepository;
    }

    /**
     * Build and traverse the data lineage DAG using BFS.
     * Returns all upstream and downstream entity types connected to the given entity type.
     */
    public Map<String, Object> getLineageGraph(Long entityTypeId) {
        EntityType root = entityTypeRepository.findById(entityTypeId).orElse(null);
        if (root == null) return null;

        List<Relationship> allRelationships = relationshipRepository.findAll();
        List<EntityType> allTypes = entityTypeRepository.findAll();

        // Build adjacency list (directed graph)
        Map<Long, List<Long>> downstream = new HashMap<>();
        Map<Long, List<Long>> upstream = new HashMap<>();
        Map<Long, String> edgeLabels = new HashMap<>();

        for (Relationship r : allRelationships) {
            Long srcId = r.getSourceEntityType().getId();
            Long tgtId = r.getTargetEntityType().getId();
            downstream.computeIfAbsent(srcId, k -> new ArrayList<>()).add(tgtId);
            upstream.computeIfAbsent(tgtId, k -> new ArrayList<>()).add(srcId);
        }

        // BFS to find all connected nodes
        Set<Long> visited = new HashSet<>();
        Queue<Long> queue = new LinkedList<>();
        queue.add(entityTypeId);
        visited.add(entityTypeId);

        while (!queue.isEmpty()) {
            Long current = queue.poll();
            for (Long neighbor : downstream.getOrDefault(current, List.of())) {
                if (visited.add(neighbor)) queue.add(neighbor);
            }
            for (Long neighbor : upstream.getOrDefault(current, List.of())) {
                if (visited.add(neighbor)) queue.add(neighbor);
            }
        }

        // Build response
        List<Map<String, Object>> nodes = new ArrayList<>();
        for (EntityType et : allTypes) {
            if (visited.contains(et.getId())) {
                Map<String, Object> node = new HashMap<>();
                node.put("id", et.getId());
                node.put("name", et.getName());
                node.put("isRoot", et.getId().equals(entityTypeId));
                nodes.add(node);
            }
        }

        List<Map<String, Object>> edges = new ArrayList<>();
        for (Relationship r : allRelationships) {
            Long srcId = r.getSourceEntityType().getId();
            Long tgtId = r.getTargetEntityType().getId();
            if (visited.contains(srcId) && visited.contains(tgtId)) {
                Map<String, Object> edge = new HashMap<>();
                edge.put("source", srcId);
                edge.put("target", tgtId);
                edge.put("name", r.getName());
                edge.put("cardinality", r.getCardinality());
                edges.add(edge);
            }
        }

        boolean hasCycle = detectCycle(allTypes.size(), downstream);

        Map<String, Object> result = new HashMap<>();
        result.put("root_id", entityTypeId);
        result.put("nodes", nodes);
        result.put("edges", edges);
        result.put("has_cycle", hasCycle);
        return result;
    }

    private boolean detectCycle(int n, Map<Long, List<Long>> adj) {
        Set<Long> visited = new HashSet<>();
        Set<Long> recStack = new HashSet<>();
        for (Long node : adj.keySet()) {
            if (dfs(node, adj, visited, recStack)) return true;
        }
        return false;
    }

    private boolean dfs(Long node, Map<Long, List<Long>> adj, Set<Long> visited, Set<Long> recStack) {
        if (recStack.contains(node)) return true;
        if (visited.contains(node)) return false;
        visited.add(node);
        recStack.add(node);
        for (Long neighbor : adj.getOrDefault(node, List.of())) {
            if (dfs(neighbor, adj, visited, recStack)) return true;
        }
        recStack.remove(node);
        return false;
    }
}
