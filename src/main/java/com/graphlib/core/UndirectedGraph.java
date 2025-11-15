package main.java.com.graphlib.core;

import java.util.*;

public class UndirectedGraph implements Graph {
    private Map<Integer, Map<Integer, Integer>> adList;
    private int edgeCount;

    public UndirectedGraph() {
        this.adList = new HashMap<>();
        this.edgeCount = 0;
    }

    @Override
    public void addVertex(int vertex) {
        adList.putIfAbsent(vertex, new HashMap<>());
    }

    @Override
    public void removeVertex(int vertex) {
        if (adList.containsKey(vertex)) {
            for (int neighbor : new ArrayList<>(adList.get(vertex).keySet())) {
                removeEdge(vertex, neighbor);
            }
            adList.remove(vertex);
        }
    }

    @Override
    public void addEdge(int from, int to) {
        addEdge(from, to, 1);
    }

    @Override
    public void addEdge(int from, int to, int weight) {
        addVertex(from);
        addVertex(to);

        if (!adList.get(from).containsKey(to)) {
            adList.get(from).put(to, weight);
            adList.get(to).put(from, weight);
            edgeCount++;
        }
    }

    @Override
    public void removeEdge(int from, int to) {
        if (adList.containsKey(from) && adList.get(from).containsKey(to)) {
            adList.get(from).remove(to);
            adList.get(to).remove(from);
            edgeCount--;
        }
    }


    @Override
    public int getWeight(int from, int to) {
        if (adList.containsKey(from) && adList.get(from).containsKey(to)) {
            return adList.get(from).get(to);
        }
        return 0;
    }

    @Override
    public boolean hasEdge(int from, int to) {
        return adList.containsKey(from) && adList.get(from).containsKey(to);
    }

    @Override
    public int getVertexCount() {
        return adList.size();
    }

    @Override
    public int getEdgeCount() {
        return edgeCount;
    }

    @Override
    public boolean isDirected() {
        return false;
    }

    @Override
    public void printGraph() {
        System.out.println("Undirected Graph:");
        Set<String> printedEdges = new HashSet<>();

        for (int vertex : adList.keySet()) {
            for (int neighbor : adList.get(vertex).keySet()) {
                String edge = Math.min(vertex, neighbor) + "-" + Math.max(vertex, neighbor);
                if (!printedEdges.contains(edge)) {
                    int weight = adList.get(vertex).get(neighbor);
                    System.out.println(vertex + " -- " + neighbor + " (" + weight + ")");
                    printedEdges.add(edge);
                }
            }
        }
    }

    @Override
    public int[] getNeighbors(int vertex) {
        if (!adList.containsKey(vertex)) {
            return new int[0];
        }
        return adList.get(vertex).keySet().stream().mapToInt(Integer::intValue).toArray();
    }

    @Override
    public int[] getVertices() {
        return adList.keySet().stream().mapToInt(Integer::intValue).toArray();
    }
}
