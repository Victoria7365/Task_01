package main.java.com.graphlib.algorithms;
import java.util.*;
import main.java.com.graphlib.core.Graph;

public class GraphFunctions {

    public static List<Integer> dfs(Graph graph, int startVertex) {
        List<Integer> result = new ArrayList<>();
        Set<Integer> visited = new HashSet<>();
        dfsRecursive(graph, startVertex, visited, result);
        return result;
    }

    private static void dfsRecursive(Graph graph, int vertex, Set<Integer> visited, List<Integer> result) {
        if (visited.contains(vertex)) return;

        visited.add(vertex);
        result.add(vertex);

        for (int neighbor : graph.getNeighbors(vertex)) {
            dfsRecursive(graph, neighbor, visited, result);
        }
    }

    public static List<Integer> bfs(Graph graph, int startVertex) {
        List<Integer> result = new ArrayList<>();
        Set<Integer> visited = new HashSet<>();
        Queue<Integer> queue = new LinkedList<>();

        queue.offer(startVertex);
        visited.add(startVertex);

        while (!queue.isEmpty()) {
            int vertex = queue.poll();
            result.add(vertex);

            for (int neighbor : graph.getNeighbors(vertex)) {
                if (!visited.contains(neighbor)) {
                    visited.add(neighbor);
                    queue.offer(neighbor);
                }
            }
        }

        return result;
    }

    public static Map<Integer, Integer> dijkstra(Graph graph, int startVertex) {
        Map<Integer, Integer> distances = new HashMap<>();
        PriorityQueue<int[]> pq = new PriorityQueue<>(Comparator.comparingInt(a -> a[1]));

        for (int vertex : graph.getVertices()) {
            distances.put(vertex, Integer.MAX_VALUE);
        }
        distances.put(startVertex, 0);
        pq.offer(new int[]{startVertex, 0});

        while (!pq.isEmpty()) {
            int[] current = pq.poll();
            int vertex = current[0];
            int currentDistance = current[1];

            if (currentDistance > distances.get(vertex)) continue;

            for (int neighbor : graph.getNeighbors(vertex)) {
                int weight = graph.getWeight(vertex, neighbor);
                int newDistance = currentDistance + weight;

                if (newDistance < distances.get(neighbor)) {
                    distances.put(neighbor, newDistance);
                    pq.offer(new int[]{neighbor, newDistance});
                }
            }
        }

        return distances;
    }

    public static List<Set<Integer>> findConnectedComponents(Graph graph) {
        List<Set<Integer>> components = new ArrayList<>();
        Set<Integer> visited = new HashSet<>();

        for (int vertex : graph.getVertices()) {
            if (!visited.contains(vertex)) {
                Set<Integer> component = new HashSet<>();
                dfsComponent(graph, vertex, visited, component);
                components.add(component);
            }
        }

        return components;
    }

    private static void dfsComponent(Graph graph, int vertex, Set<Integer> visited, Set<Integer> component) {
        if (visited.contains(vertex)) return;

        visited.add(vertex);
        component.add(vertex);

        for (int neighbor : graph.getNeighbors(vertex)) {
            dfsComponent(graph, neighbor, visited, component);
        }
    }

    public static boolean hasCycle(Graph graph) {
        Set<Integer> visited = new HashSet<>();
        Set<Integer> recursionStack = new HashSet<>();

        for (int vertex : graph.getVertices()) {
            if (!visited.contains(vertex)) {
                if (hasCycleDfs(graph, vertex, visited, recursionStack)) {
                    return true;
                }
            }
        }
        return false;
    }

    private static boolean hasCycleDfs(Graph graph, int vertex, Set<Integer> visited, Set<Integer> recursionStack) {
        visited.add(vertex);
        recursionStack.add(vertex);

        for (int neighbor : graph.getNeighbors(vertex)) {
            if (!visited.contains(neighbor)) {
                if (hasCycleDfs(graph, neighbor, visited, recursionStack)) {
                    return true;
                }
            } else if (recursionStack.contains(neighbor)) {
                return true;
            }
        }

        recursionStack.remove(vertex);
        return false;
    }

    public static List<Integer> topologicalSort(Graph graph) {
        if (!graph.isDirected()) {
            throw new IllegalArgumentException("Topological sort only works for directed graphs");
        }

        List<Integer> result = new ArrayList<>();
        Set<Integer> visited = new HashSet<>();
        Set<Integer> temp = new HashSet<>();

        for (int vertex : graph.getVertices()) {
            if (!visited.contains(vertex)) {
                if (!topologicalDfs(graph, vertex, visited, temp, result)) {
                    throw new IllegalArgumentException("Graph has cycles, topological sort not possible");
                }
            }
        }

        Collections.reverse(result);
        return result;
    }

    private static boolean topologicalDfs(Graph graph, int vertex, Set<Integer> visited,
                                          Set<Integer> temp, List<Integer> result) {
        if (temp.contains(vertex)) return false;
        if (visited.contains(vertex)) return true;

        visited.add(vertex);
        temp.add(vertex);

        for (int neighbor : graph.getNeighbors(vertex)) {
            if (!topologicalDfs(graph, neighbor, visited, temp, result)) {
                return false;
            }
        }

        temp.remove(vertex);
        result.add(vertex);
        return true;
    }
}
