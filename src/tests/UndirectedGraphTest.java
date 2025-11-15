package tests;

import static org.junit.jupiter.api.Assertions.*;

import main.java.com.graphlib.core.UndirectedGraph;
import org.junit.jupiter.api.Test;

public class UndirectedGraphTest {

    @Test
    public void testAddEdgeUndirected() {
        UndirectedGraph graph = new UndirectedGraph();
        graph.addEdge(1, 2, 5);

        assertTrue(graph.hasEdge(1, 2));
        assertTrue(graph.hasEdge(2, 1));
        assertEquals(5, graph.getWeight(1, 2));
        assertEquals(5, graph.getWeight(2, 1));
    }

    @Test
    public void testRemoveEdgeUndirected() {
        UndirectedGraph graph = new UndirectedGraph();
        graph.addEdge(1, 2);
        graph.addEdge(2, 3);

        graph.removeEdge(1, 2);

        assertFalse(graph.hasEdge(1, 2));
        assertFalse(graph.hasEdge(2, 1));
        assertTrue(graph.hasEdge(2, 3));
        assertTrue(graph.hasEdge(3, 2));
    }

    @Test
    public void testGetNeighborsUndirected() {
        UndirectedGraph graph = new UndirectedGraph();
        graph.addEdge(1, 2);
        graph.addEdge(1, 3);
        graph.addEdge(2, 3);

        int[] neighbors1 = graph.getNeighbors(1);
        int[] neighbors2 = graph.getNeighbors(2);
        int[] neighbors3 = graph.getNeighbors(3);

        assertEquals(2, neighbors1.length);
        assertEquals(2, neighbors2.length);
        assertEquals(2, neighbors3.length);
    }

    @Test
    public void testRemoveVertexUndirected() {
        UndirectedGraph graph = new UndirectedGraph();
        graph.addEdge(1, 2);
        graph.addEdge(2, 3);
        graph.addEdge(3, 1);

        graph.removeVertex(2);

        assertFalse(graph.hasEdge(1, 2));
        assertFalse(graph.hasEdge(2, 1));
        assertFalse(graph.hasEdge(2, 3));
        assertFalse(graph.hasEdge(3, 2));
        assertTrue(graph.hasEdge(1, 3));
        assertTrue(graph.hasEdge(3, 1));
    }

    @Test
    public void testIsDirectedUndirected() {
        UndirectedGraph graph = new UndirectedGraph();
        assertFalse(graph.isDirected());
    }
}
