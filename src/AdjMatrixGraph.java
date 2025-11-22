//Written by Robert Albetel
import java.util.*;
public class AdjMatrixGraph {
    public static final int DEF_VERT_COUNT = 10;
    private double[][] adjMatrix;
    private LinkedList<Integer> markedList;
    private Queue<Integer> bfsQueue;

    public AdjMatrixGraph() {
        init(DEF_VERT_COUNT);
    }
    public AdjMatrixGraph(int vertCount) {
        init(vertCount);
    }
    private void init(int vertCount) {
        if(vertCount <= 1) {
            init(DEF_VERT_COUNT);
            return;
        }
        adjMatrix = new double[vertCount][vertCount];
        for(int i = 0; i < vertCount; i++) {
            for(int j = 0; j < vertCount; j++) {
                adjMatrix[i][j] = 0;
            }
        }
        markedList = new LinkedList<>();
        bfsQueue = new LinkedList<>();

    }
    public void addEdge(int src, int dest, double weight) {
        if(!isValid(src) || !isValid(dest)) {
            return;
        }
        adjMatrix[src][dest] = weight;
    }
    private boolean isValid(int vertex) {
        return vertex >= 0 && vertex < adjMatrix.length;
    }
    public void printAdjMatrix() {
        for(double[] row : adjMatrix) {
            for(int j = 0; j < adjMatrix.length; j++) {
                System.out.print(row[j] + " ");
            }
            System.out.println();
        }
    }
    public void printDFS() {
        markedList.clear();
        printDFS(0);
    }
    public void printDFSFrom(int ind) {
        markedList.clear();
        printDFS(ind);
    }
    private void printDFS(int index) {
        System.out.println(index);
        markedList.add(index);
        for(int i = 0; i < adjMatrix.length; i++) {
            if(adjMatrix[index][i] != 0 && !markedList.contains(i)) {
                printDFS(i);
            }
        }
    }
    public void printBFS() {
        printBFSFrom(0);
    }
    public void printBFSFrom(int startIndex) {
        markedList.clear();
        bfsQueue.clear();
        bfsQueue.add(startIndex);
        markedList.add(startIndex);
        System.out.println(startIndex);
        while(!bfsQueue.isEmpty()) {
            int index = bfsQueue.remove();
            markedList.add(index);
            for(int i = 0; i < adjMatrix.length; i++) {
                if(!markedList.contains(i) && !bfsQueue.contains(i) && adjMatrix[index][i] != 0.0) {
                    System.out.println(i);
                    bfsQueue.add(i);
                }
            }
        }
    }
}