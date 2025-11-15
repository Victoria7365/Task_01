package tests;

import static org.junit.jupiter.api.Assertions.*;

import main.java.com.graphlib.core.DirectedGraph;
import org.junit.jupiter.api.Test;
import java.util.Arrays;

public class DirectedGraphTest {

    @Test
    public void testAddVertex() {
        DirectedGraph graph = new DirectedGraph();
        graph.addVertex(1);
        graph.addVertex(2);

        int[] vertices = graph.getVertices();
        assertEquals(2, vertices.length);
        assertTrue(Arrays.stream(vertices).anyMatch(v -> v == 1));
        assertTrue(Arrays.stream(vertices).anyMatch(v -> v == 2));
    }

    @Test
    public void testAddEdge() {
        DirectedGraph graph = new DirectedGraph();
        graph.addEdge(1, 2, 5);

        assertTrue(graph.hasEdge(1, 2));
        assertEquals(5, graph.getWeight(1, 2));
        assertFalse(graph.hasEdge(2, 1));
    }

    @Test
    public void testRemoveVertex() {
        DirectedGraph graph = new DirectedGraph();
        graph.addEdge(1, 2);
        graph.addEdge(2, 3);
        graph.addEdge(3, 1);

        graph.removeVertex(2);

        assertFalse(graph.hasEdge(1, 2));
        assertFalse(graph.hasEdge(2, 3));
        assertTrue(graph.hasEdge(3, 1));
        assertEquals(2, graph.getVertexCount());
    }

    @Test
    public void testGetNeighbors() {
        DirectedGraph graph = new DirectedGraph();
        graph.addEdge(1, 2);
        graph.addEdge(1, 3);
        graph.addEdge(2, 3);

        int[] neighbors = graph.getNeighbors(1);
        assertEquals(2, neighbors.length);
        assertTrue(Arrays.stream(neighbors).anyMatch(n -> n == 2));
        assertTrue(Arrays.stream(neighbors).anyMatch(n -> n == 3));
    }

    @Test
    public void testEdgeCount() {
        DirectedGraph graph = new DirectedGraph();
        graph.addEdge(1, 2);
        graph.addEdge(2, 3);
        graph.addEdge(3, 1);

        assertEquals(3, graph.getEdgeCount());

        graph.removeEdge(1, 2);
        assertEquals(2, graph.getEdgeCount());
    }

    @Test
    public void testIsDirected() {
        DirectedGraph graph = new DirectedGraph();
        assertTrue(graph.isDirected());
    }
}
