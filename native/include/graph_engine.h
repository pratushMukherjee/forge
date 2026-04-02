#pragma once
#include <vector>
#include <unordered_map>
#include <string>
#include <utility>
#include <limits>

class GraphEngine {
public:
    void addEdge(int source, int target, double weight = 1.0);
    std::vector<int> bfs(int start) const;
    std::vector<int> dfs(int start) const;
    std::unordered_map<int, double> dijkstra(int start) const;
    bool hasCycle() const;
    std::vector<int> topologicalSort() const;
    std::vector<std::vector<int>> getConnectedComponents() const;
    int nodeCount() const;
    int edgeCount() const;

private:
    std::unordered_map<int, std::vector<std::pair<int, double>>> adjacency;
    void dfsHelper(int node, std::unordered_map<int, bool>& visited, std::vector<int>& result) const;
    bool cycleDfs(int node, std::unordered_map<int, int>& state) const;
    void topoHelper(int node, std::unordered_map<int, bool>& visited, std::vector<int>& stack) const;
};
