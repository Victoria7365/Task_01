package main.java.com.graphlib.core;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class DirectedGraph implements Graph {
    private Map<Integer, Map<Integer, Integer>> adList;
    private int edgeCount;

    public DirectedGraph() {
        this.adList = new HashMap<>();
        this.edgeCount = 0;
    }

    @Override
    public void addVertex(int vertex) {
        adList.putIfAbsent(vertex, new HashMap<>());
    }

    @Override
    public void removeVertex(int vertex) {
        if(adList.containsKey(vertex)) {
            edgeCount -= adList.get(vertex).size();
            adList.remove(vertex);

            for (Map<Integer, Integer> neighboors : adList.values()) {
                if (neighboors.containsKey(vertex)) {
                    neighboors.remove(vertex);
                    edgeCount--;
                }
            }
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

        if(!adList.get(from).containsKey(to)) {
            adList.get(from).put(to, weight);
            edgeCount++;
        }
    }

    @Override
    public void removeEdge(int from, int to) {
        if (adList.containsKey(from) && adList.get(from).containsKey(to)) {
            adList.get(from).remove(to);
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
        return true;
    }

    @Override
    public void printGraph() {
        System.out.println("Directed Graph:");
        for (int vertex : adList.keySet()) {
            System.out.println(vertex + " ->");
            for (int neighbor : adList.get(vertex).keySet()) {
                int weight = adList.get(vertex).get(neighbor);
                System.out.println(neighbor + "(" + weight + ") ");
            }
            System.out.println();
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