package main.java.com.graphlib.demo;

import main.java.com.graphlib.algorithms.GraphFunctions;
import main.java.com.graphlib.core.DirectedGraph;
import main.java.com.graphlib.core.Graph;
import main.java.com.graphlib.core.UndirectedGraph;
import main.java.com.graphlib.generator.GraphGenerator;

import java.util.List;
import java.util.Map;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== Демонстрация библиотеки для работы с графами ===\n");

        System.out.println("1. ОРИЕНТИРОВАННЫЙ ГРАФ");
        Graph directedGraph = new DirectedGraph();
        directedGraph.addEdge(0, 1, 5);
        directedGraph.addEdge(0, 2, 3);
        directedGraph.addEdge(1, 2, 2);
        directedGraph.addEdge(2, 3, 7);
        directedGraph.addEdge(3, 0, 1);
        directedGraph.printGraph();

        System.out.println("\nDFS от вершины 0: " + GraphFunctions.dfs(directedGraph, 0));
        System.out.println("BFS от вершины 0: " + GraphFunctions.bfs(directedGraph, 0));
        System.out.println("Алгоритм Дейкстры от вершины 0: " + GraphFunctions.dijkstra(directedGraph, 0));
        System.out.println("Содержит циклы: " + GraphFunctions.hasCycle(directedGraph));

        System.out.println("\n2. НЕОРИЕНТИРОВАННЫЙ ГРАФ");
        Graph undirectedGraph = new UndirectedGraph();
        undirectedGraph.addEdge(0, 1, 4);
        undirectedGraph.addEdge(0, 2, 1);
        undirectedGraph.addEdge(1, 2, 2);
        undirectedGraph.addEdge(2, 3, 3);
        undirectedGraph.addEdge(3, 4, 5);
        undirectedGraph.printGraph();

        System.out.println("\nКомпоненты связности: " + GraphFunctions.findConnectedComponents(undirectedGraph));
        System.out.println("Алгоритм Дейкстры от вершины 0: " + GraphFunctions.dijkstra(undirectedGraph, 0));

        System.out.println("\n3. СЛУЧАЙНЫЕ ГРАФЫ");

        System.out.println("\nСлучайный ориентированный граф:");
        Graph randomDirected = GraphGenerator.generateRandomGraph(true, 6, 8, true, 1, 10);
        randomDirected.printGraph();

        System.out.println("\nСвязный неориентированный граф:");
        Graph connectedUndirected = GraphGenerator.generateConnectedGraph(false, 8, 0.3, true, 1, 5);
        connectedUndirected.printGraph();
        System.out.println("Компоненты связности: " + GraphFunctions.findConnectedComponents(connectedUndirected));

        System.out.println("\n4. ТОПОЛОГИЧЕСКАЯ СОРТИРОВКА");
        Graph dag = new DirectedGraph();
        dag.addEdge(5, 2);
        dag.addEdge(5, 0);
        dag.addEdge(4, 0);
        dag.addEdge(4, 1);
        dag.addEdge(2, 3);
        dag.addEdge(3, 1);
        dag.printGraph();

        try {
            System.out.println("Топологическая сортировка: " + GraphFunctions.topologicalSort(dag));
        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }

        System.out.println("\n5. СРАВНЕНИЕ ПРОИЗВОДИТЕЛЬНОСТИ");
        compareAlgorithms();
    }

    private static void compareAlgorithms() {
        Graph largeGraph = GraphGenerator.generateConnectedGraph(false, 1000, 0.1, true, 1, 10);

        long startTime = System.currentTimeMillis();
        List<Integer> dfsResult = GraphFunctions.dfs(largeGraph, 0);
        long dfsTime = System.currentTimeMillis() - startTime;

        startTime = System.currentTimeMillis();
        List<Integer> bfsResult = GraphFunctions.bfs(largeGraph, 0);
        long bfsTime = System.currentTimeMillis() - startTime;

        startTime = System.currentTimeMillis();
        Map<Integer, Integer> dijkstraResult = GraphFunctions.dijkstra(largeGraph, 0);
        long dijkstraTime = System.currentTimeMillis() - startTime;

        System.out.println("Время выполнения на графе с 1000 вершинами:");
        System.out.println("DFS: " + dfsTime + "ms");
        System.out.println("BFS: " + bfsTime + "ms");
        System.out.println("Дейкстра: " + dijkstraTime + "ms");
    }
}
