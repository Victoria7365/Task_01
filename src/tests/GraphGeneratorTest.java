package tests;

import static org.junit.jupiter.api.Assertions.*;

import main.java.com.graphlib.core.Graph;
import main.java.com.graphlib.generator.GraphGenerator;
import org.junit.jupiter.api.Test;

public class GraphGeneratorTest {

    @Test
    public void testGenerateRandomDirectedGraph() {
        Graph graph = GraphGenerator.generateRandomGraph(true, 10, 15, false, 1, 1);

        assertEquals(10, graph.getVertexCount());
        assertEquals(15, graph.getEdgeCount());
        assertTrue(graph.isDirected());
    }

    @Test
    public void testGenerateRandomUndirectedGraph() {
        Graph graph = GraphGenerator.generateRandomGraph(false, 8, 12, true, 1, 10);

        assertEquals(8, graph.getVertexCount());
        assertEquals(12, graph.getEdgeCount());
        assertFalse(graph.isDirected());
    }

    @Test
    public void testGenerateConnectedGraph() {
        Graph graph = GraphGenerator.generateConnectedGraph(false, 5, 0.5, false, 1, 1);

        assertEquals(5, graph.getVertexCount());
        // Связный граф с 5 вершинами должен иметь минимум 4 ребра
        assertTrue(graph.getEdgeCount() >= 4);
        assertFalse(graph.isDirected());
    }

    @Test
    public void testGenerateConnectedGraphHighDensity() {
        Graph graph = GraphGenerator.generateConnectedGraph(true, 6, 0.8, true, 1, 5);

        assertEquals(6, graph.getVertexCount());
        assertTrue(graph.isDirected());
        // Проверяем, что веса в заданном диапазоне
        int[] vertices = graph.getVertices();
        for (int v : vertices) {
            int[] neighbors = graph.getNeighbors(v);
            for (int n : neighbors) {
                int weight = graph.getWeight(v, n);
                assertTrue(weight >= 1 && weight <= 5);
            }
        }
    }

    @Test
    public void testGraphProperties() {
        Graph graph = GraphGenerator.generateRandomGraph(true, 20, 50, true, 5, 15);

        assertEquals(20, graph.getVertexCount());
        assertEquals(50, graph.getEdgeCount());

        // Проверяем, что все веса в правильном диапазоне
        int[] vertices = graph.getVertices();
        for (int v : vertices) {
            int[] neighbors = graph.getNeighbors(v);
            for (int n : neighbors) {
                int weight = graph.getWeight(v, n);
                assertTrue(weight >= 5 && weight <= 15,
                        "Weight " + weight + " not in range [5, 15]");
            }
        }
    }
}
