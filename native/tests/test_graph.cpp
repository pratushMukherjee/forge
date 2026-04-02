#include "graph_engine.h"
#include <iostream>
#include <cassert>
#include <algorithm>

int tests_passed = 0;
int tests_total = 0;

#define TEST(name) void name(); struct name##_reg { name##_reg() { tests_total++; std::cout << "Running " #name "... "; name(); tests_passed++; std::cout << "PASSED\n"; } } name##_instance; void name()

TEST(test_bfs_order) {
    GraphEngine g;
    g.addEdge(0, 1); g.addEdge(0, 2); g.addEdge(1, 3); g.addEdge(2, 3);
    auto result = g.bfs(0);
    assert(result[0] == 0);
    assert(result.size() == 4);
    // 1 and 2 should come before 3
    auto pos1 = std::find(result.begin(), result.end(), 1);
    auto pos3 = std::find(result.begin(), result.end(), 3);
    assert(pos1 < pos3);
}

TEST(test_dfs_visits_all) {
    GraphEngine g;
    g.addEdge(0, 1); g.addEdge(0, 2); g.addEdge(1, 3);
    auto result = g.dfs(0);
    assert(result.size() == 4);
    assert(result[0] == 0);
}

TEST(test_dijkstra_shortest_path) {
    GraphEngine g;
    g.addEdge(0, 1, 4); g.addEdge(0, 2, 1); g.addEdge(2, 1, 2);
    auto dist = g.dijkstra(0);
    assert(dist[0] == 0);
    assert(dist[2] == 1);
    assert(dist[1] == 3); // 0->2->1 = 1+2 = 3, shorter than 0->1 = 4
}

TEST(test_cycle_detection_positive) {
    GraphEngine g;
    g.addEdge(0, 1); g.addEdge(1, 2); g.addEdge(2, 0);
    assert(g.hasCycle() == true);
}

TEST(test_cycle_detection_negative) {
    GraphEngine g;
    g.addEdge(0, 1); g.addEdge(1, 2); g.addEdge(0, 2);
    assert(g.hasCycle() == false);
}

TEST(test_topological_sort) {
    GraphEngine g;
    g.addEdge(0, 1); g.addEdge(0, 2); g.addEdge(1, 3); g.addEdge(2, 3);
    auto result = g.topologicalSort();
    assert(result.size() == 4);
    // 0 must come before 1 and 2; 1 and 2 must come before 3
    auto pos0 = std::find(result.begin(), result.end(), 0);
    auto pos3 = std::find(result.begin(), result.end(), 3);
    assert(pos0 < pos3);
}

TEST(test_connected_components) {
    GraphEngine g;
    g.addEdge(0, 1); g.addEdge(2, 3);
    auto comps = g.getConnectedComponents();
    assert(comps.size() == 2);
}

TEST(test_node_and_edge_count) {
    GraphEngine g;
    g.addEdge(0, 1); g.addEdge(1, 2); g.addEdge(2, 3);
    assert(g.nodeCount() == 4);
    assert(g.edgeCount() == 3);
}

int main() {
    std::cout << "\n" << tests_passed << "/" << tests_total << " tests passed.\n";
    return tests_passed == tests_total ? 0 : 1;
}
