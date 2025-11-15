package tests;

import static org.junit.jupiter.api.Assertions.*;

import main.java.com.graphlib.algorithms.GraphFunctions;
import main.java.com.graphlib.core.DirectedGraph;
import main.java.com.graphlib.core.Graph;
import main.java.com.graphlib.core.UndirectedGraph;
import org.junit.jupiter.api.Test;
import java.util.*;

public class GraphFunctionsTest {

    @Test
    public void testDFSDirected() {
        Graph graph = new DirectedGraph();
        graph.addEdge(0, 1);
        graph.addEdge(0, 2);
        graph.addEdge(1, 3);
        graph.addEdge(2, 3);

        List<Integer> result = GraphFunctions.dfs(graph, 0);
        assertEquals(4, result.size());
        assertEquals(0, result.get(0));
        assertTrue(result.containsAll(Arrays.asList(1, 2, 3)));
    }

    @Test
    public void testBFSDirected() {
        Graph graph = new DirectedGraph();
        graph.addEdge(0, 1);
        graph.addEdge(0, 2);
        graph.addEdge(1, 3);
        graph.addEdge(2, 3);

        List<Integer> result = GraphFunctions.bfs(graph, 0);
        assertEquals(4, result.size());
        assertEquals(0, result.get(0));
    }

    @Test
    public void testDijkstra() {
        Graph graph = new DirectedGraph();
        graph.addEdge(0, 1, 4);
        graph.addEdge(0, 2, 1);
        graph.addEdge(2, 1, 2);
        graph.addEdge(1, 3, 1);
        graph.addEdge(2, 3, 5);

        Map<Integer, Integer> distances = GraphFunctions.dijkstra(graph, 0);

        assertEquals(0, distances.get(0));
        assertEquals(3, distances.get(1)); // 0→2→1 = 1+2=3
        assertEquals(1, distances.get(2));
        assertEquals(4, distances.get(3)); // 0→2→1→3 = 1+2+1=4
    }

    @Test
    public void testConnectedComponents() {
        Graph graph = new UndirectedGraph();
        graph.addEdge(0, 1);
        graph.addEdge(1, 2);
        graph.addEdge(3, 4);
        graph.addVertex(5);

        List<Set<Integer>> components = GraphFunctions.findConnectedComponents(graph);

        assertEquals(3, components.size());
        boolean foundComponent1 = components.stream()
                .anyMatch(comp -> comp.containsAll(Arrays.asList(0, 1, 2)) && comp.size() == 3);
        boolean foundComponent2 = components.stream()
                .anyMatch(comp -> comp.containsAll(Arrays.asList(3, 4)) && comp.size() == 2);
        boolean foundComponent3 = components.stream()
                .anyMatch(comp -> comp.contains(5) && comp.size() == 1);

        assertTrue(foundComponent1);
        assertTrue(foundComponent2);
        assertTrue(foundComponent3);
    }

    @Test
    public void testCycleDetection() {
        Graph graphWithCycle = new DirectedGraph();
        graphWithCycle.addEdge(0, 1);
        graphWithCycle.addEdge(1, 2);
        graphWithCycle.addEdge(2, 0);

        Graph graphWithoutCycle = new DirectedGraph();
        graphWithoutCycle.addEdge(0, 1);
        graphWithoutCycle.addEdge(1, 2);

        assertTrue(GraphFunctions.hasCycle(graphWithCycle));
        assertFalse(GraphFunctions.hasCycle(graphWithoutCycle));
    }

    @Test
    public void testTopologicalSort() {
        Graph graph = new DirectedGraph();
        graph.addEdge(5, 2);
        graph.addEdge(5, 0);
        graph.addEdge(4, 0);
        graph.addEdge(4, 1);
        graph.addEdge(2, 3);
        graph.addEdge(3, 1);

        List<Integer> result = GraphFunctions.topologicalSort(graph);

        assertEquals(6, result.size());
        assertTrue(result.indexOf(5) < result.indexOf(2));
        assertTrue(result.indexOf(5) < result.indexOf(0));
        assertTrue(result.indexOf(4) < result.indexOf(0));
        assertTrue(result.indexOf(4) < result.indexOf(1));
        assertTrue(result.indexOf(2) < result.indexOf(3));
        assertTrue(result.indexOf(3) < result.indexOf(1));
    }

    @Test
    public void testTopologicalSortWithCycleThrowsException() {
        Graph graph = new DirectedGraph();
        graph.addEdge(0, 1);
        graph.addEdge(1, 2);
        graph.addEdge(2, 0);

        assertThrows(IllegalArgumentException.class, () -> {
            GraphFunctions.topologicalSort(graph);
        });
    }
}
