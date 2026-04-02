cmake_minimum_required(VERSION 3.14)
project(forge-graph-engine LANGUAGES CXX)

set(CMAKE_CXX_STANDARD 17)
set(CMAKE_CXX_STANDARD_REQUIRED ON)

include_directories(include)

add_executable(graph_engine src/main.cpp src/graph_engine.cpp)
add_executable(test_graph tests/test_graph.cpp src/graph_engine.cpp)

enable_testing()
add_test(NAME GraphEngineTests COMMAND test_graph)
