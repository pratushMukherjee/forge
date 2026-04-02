#include "graph_engine.h"
#include <queue>
#include <algorithm>
#include <set>

void GraphEngine::addEdge(int source, int target, double weight) {
    adjacency[source].push_back({target, weight});
    if (adjacency.find(target) == adjacency.end()) {
        adjacency[target] = {};
    }
}

std::vector<int> GraphEngine::bfs(int start) const {
    std::vector<int> result;
    std::unordered_map<int, bool> visited;
    std::queue<int> q;
    q.push(start);
    visited[start] = true;
    while (!q.empty()) {
        int node = q.front(); q.pop();
        result.push_back(node);
        auto it = adjacency.find(node);
        if (it != adjacency.end()) {
            for (const auto& [neighbor, w] : it->second) {
                if (!visited[neighbor]) {
                    visited[neighbor] = true;
                    q.push(neighbor);
                }
            }
        }
    }
    return result;
}

std::vector<int> GraphEngine::dfs(int start) const {
    std::vector<int> result;
    std::unordered_map<int, bool> visited;
    dfsHelper(start, visited, result);
    return result;
}

void GraphEngine::dfsHelper(int node, std::unordered_map<int, bool>& visited, std::vector<int>& result) const {
    visited[node] = true;
    result.push_back(node);
    auto it = adjacency.find(node);
    if (it != adjacency.end()) {
        for (const auto& [neighbor, w] : it->second) {
            if (!visited[neighbor]) {
                dfsHelper(neighbor, visited, result);
            }
        }
    }
}

std::unordered_map<int, double> GraphEngine::dijkstra(int start) const {
    std::unordered_map<int, double> dist;
    for (const auto& [node, _] : adjacency) {
        dist[node] = std::numeric_limits<double>::infinity();
    }
    dist[start] = 0;

    using PQItem = std::pair<double, int>;
    std::priority_queue<PQItem, std::vector<PQItem>, std::greater<PQItem>> pq;
    pq.push({0, start});

    while (!pq.empty()) {
        auto [d, u] = pq.top(); pq.pop();
        if (d > dist[u]) continue;
        auto it = adjacency.find(u);
        if (it != adjacency.end()) {
            for (const auto& [v, w] : it->second) {
                if (dist[u] + w < dist[v]) {
                    dist[v] = dist[u] + w;
                    pq.push({dist[v], v});
                }
            }
        }
    }
    return dist;
}

bool GraphEngine::hasCycle() const {
    std::unordered_map<int, int> state; // 0=white, 1=gray, 2=black
    for (const auto& [node, _] : adjacency) state[node] = 0;
    for (const auto& [node, _] : adjacency) {
        if (state[node] == 0 && cycleDfs(node, state)) return true;
    }
    return false;
}

bool GraphEngine::cycleDfs(int node, std::unordered_map<int, int>& state) const {
    state[node] = 1;
    auto it = adjacency.find(node);
    if (it != adjacency.end()) {
        for (const auto& [neighbor, w] : it->second) {
            if (state[neighbor] == 1) return true;
            if (state[neighbor] == 0 && cycleDfs(neighbor, state)) return true;
        }
    }
    state[node] = 2;
    return false;
}

std::vector<int> GraphEngine::topologicalSort() const {
    std::vector<int> result;
    std::unordered_map<int, bool> visited;
    for (const auto& [node, _] : adjacency) {
        if (!visited[node]) topoHelper(node, visited, result);
    }
    std::reverse(result.begin(), result.end());
    return result;
}

void GraphEngine::topoHelper(int node, std::unordered_map<int, bool>& visited, std::vector<int>& stack) const {
    visited[node] = true;
    auto it = adjacency.find(node);
    if (it != adjacency.end()) {
        for (const auto& [neighbor, w] : it->second) {
            if (!visited[neighbor]) topoHelper(neighbor, visited, stack);
        }
    }
    stack.push_back(node);
}

std::vector<std::vector<int>> GraphEngine::getConnectedComponents() const {
    std::unordered_map<int, bool> visited;
    std::unordered_map<int, std::vector<std::pair<int, double>>> undirected;
    for (const auto& [u, edges] : adjacency) {
        for (const auto& [v, w] : edges) {
            undirected[u].push_back({v, w});
            undirected[v].push_back({u, w});
        }
    }

    std::vector<std::vector<int>> components;
    for (const auto& [node, _] : adjacency) {
        if (!visited[node]) {
            std::vector<int> component;
            std::queue<int> q;
            q.push(node);
            visited[node] = true;
            while (!q.empty()) {
                int curr = q.front(); q.pop();
                component.push_back(curr);
                for (const auto& [neighbor, w] : undirected[curr]) {
                    if (!visited[neighbor]) {
                        visited[neighbor] = true;
                        q.push(neighbor);
                    }
                }
            }
            std::sort(component.begin(), component.end());
            components.push_back(component);
        }
    }
    return components;
}

int GraphEngine::nodeCount() const { return adjacency.size(); }
int GraphEngine::edgeCount() const {
    int count = 0;
    for (const auto& [_, edges] : adjacency) count += edges.size();
    return count;
}
