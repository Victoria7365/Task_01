package main.java.com.graphlib.core;

import java.util.*;

public interface Graph {
    void addVertex(int vertex);
    void removeVertex(int vertex);
    void addEdge(int from, int to);
    void addEdge(int from, int to, int weight);
    void removeEdge(int from, int to);
    int getWeight(int from, int to);
    boolean hasEdge(int from, int to);
    int getVertexCount();
    int getEdgeCount();
    boolean isDirected();
    void printGraph();

    int[] getNeighbors(int vertex);

    int [] getVertices();
}
