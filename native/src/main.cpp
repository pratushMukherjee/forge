#include "graph_engine.h"
#include <iostream>
#include <fstream>
#include <sstream>
#include <string>

void printUsage() {
    std::cout << "Usage: graph_engine --input <file.csv> --operation <op> [--start <node>]\n"
              << "Operations: bfs, dfs, shortest-path, cycle-detect, topo-sort, components\n"
              << "CSV format: source,target,weight\n";
}

GraphEngine loadGraph(const std::string& path) {
    GraphEngine g;
    std::ifstream file(path);
    std::string line;
    std::getline(file, line); // skip header
    while (std::getline(file, line)) {
        std::istringstream ss(line);
        std::string src, tgt, wt;
        std::getline(ss, src, ',');
        std::getline(ss, tgt, ',');
        std::getline(ss, wt, ',');
        g.addEdge(std::stoi(src), std::stoi(tgt), wt.empty() ? 1.0 : std::stod(wt));
    }
    return g;
}

int main(int argc, char* argv[]) {
    std::string inputFile, operation;
    int startNode = 0;

    for (int i = 1; i < argc; i++) {
        std::string arg = argv[i];
        if (arg == "--input" && i + 1 < argc) inputFile = argv[++i];
        else if (arg == "--operation" && i + 1 < argc) operation = argv[++i];
        else if (arg == "--start" && i + 1 < argc) startNode = std::stoi(argv[++i]);
        else if (arg == "--help") { printUsage(); return 0; }
    }

    if (inputFile.empty() || operation.empty()) { printUsage(); return 1; }

    GraphEngine g = loadGraph(inputFile);
    std::cout << "Graph loaded: " << g.nodeCount() << " nodes, " << g.edgeCount() << " edges\n";

    if (operation == "bfs") {
        auto result = g.bfs(startNode);
        std::cout << "BFS from " << startNode << ": ";
        for (int n : result) std::cout << n << " ";
        std::cout << "\n";
    } else if (operation == "dfs") {
        auto result = g.dfs(startNode);
        std::cout << "DFS from " << startNode << ": ";
        for (int n : result) std::cout << n << " ";
        std::cout << "\n";
    } else if (operation == "shortest-path") {
        auto dist = g.dijkstra(startNode);
        std::cout << "Shortest paths from " << startNode << ":\n";
        for (const auto& [node, d] : dist) {
            std::cout << "  -> " << node << ": " << d << "\n";
        }
    } else if (operation == "cycle-detect") {
        std::cout << "Has cycle: " << (g.hasCycle() ? "YES" : "NO") << "\n";
    } else if (operation == "topo-sort") {
        auto result = g.topologicalSort();
        std::cout << "Topological order: ";
        for (int n : result) std::cout << n << " ";
        std::cout << "\n";
    } else if (operation == "components") {
        auto comps = g.getConnectedComponents();
        std::cout << "Connected components: " << comps.size() << "\n";
        for (size_t i = 0; i < comps.size(); i++) {
            std::cout << "  Component " << i << ": ";
            for (int n : comps[i]) std::cout << n << " ";
            std::cout << "\n";
        }
    }
    return 0;
}
