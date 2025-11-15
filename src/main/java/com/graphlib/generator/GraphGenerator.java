package main.java.com.graphlib.generator;

import main.java.com.graphlib.core.DirectedGraph;
import main.java.com.graphlib.core.UndirectedGraph;
import main.java.com.graphlib.core.Graph;

import java.util.Random;

public class GraphGenerator {
    private static final Random random = new Random();

    public static Graph generateRandomGraph(boolean directed, int vertices, int edges,
                                            boolean weighted, int minWeight, int maxWeight) {
        Graph graph = directed ? new DirectedGraph() : new UndirectedGraph();

        for (int i = 0; i < vertices; i++) {
            graph.addVertex(i);
        }

        int maxPossibleEdges = directed ? vertices * (vertices - 1) : vertices * (vertices - 1) / 2;
        edges = Math.min(edges, maxPossibleEdges);

        int addedEdges = 0;
        while (addedEdges < edges) {
            int from = random.nextInt(vertices);
            int to = random.nextInt(vertices);

            if (from != to && !graph.hasEdge(from, to)) {
                if (weighted) {
                    int weight = minWeight + random.nextInt(maxWeight - minWeight + 1);
                    graph.addEdge(from, to, weight);
                } else {
                    graph.addEdge(from, to);
                }
                addedEdges++;
            }
        }

        return graph;
    }

    public static Graph generateConnectedGraph(boolean directed, int vertices, double density,
                                               boolean weighted, int minWeight, int maxWeight) {
        Graph graph = directed ? new DirectedGraph() : new UndirectedGraph();

        for (int i = 0; i < vertices; i++) {
            graph.addVertex(i);
        }

        for (int i = 1; i < vertices; i++) {
            int parent = random.nextInt(i);
            if (weighted) {
                int weight = minWeight + random.nextInt(maxWeight - minWeight + 1);
                graph.addEdge(parent, i, weight);
            } else {
                graph.addEdge(parent, i);
            }
        }

        int maxAdditionalEdges = directed ?
                vertices * (vertices - 1) - (vertices - 1) :
                vertices * (vertices - 1) / 2 - (vertices - 1);

        int targetAdditionalEdges = (int)(maxAdditionalEdges * density);

        int addedEdges = 0;
        while (addedEdges < targetAdditionalEdges) {
            int from = random.nextInt(vertices);
            int to = random.nextInt(vertices);

            if (from != to && !graph.hasEdge(from, to)) {
                if (weighted) {
                    int weight = minWeight + random.nextInt(maxWeight - minWeight + 1);
                    graph.addEdge(from, to, weight);
                } else {
                    graph.addEdge(from, to);
                }
                addedEdges++;
            }
        }

        return graph;
    }
}