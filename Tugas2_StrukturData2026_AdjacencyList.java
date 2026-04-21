import java.util.*;
public class Tugas2_StrukturData2026_AdjacencyList {
    private ArrayList<ArrayList<Integer>> adjList;
    private int V;
    public Tugas2_StrukturData2026_AdjacencyList(int V) {
        this.V = V;
        adjList = new ArrayList<>();
        for (int i = 0; i <= V; i++) {
            adjList.add(new ArrayList<>());
        }
    } public void addEdge(int u, int v) {
        adjList.get(u).add(v);
        adjList.get(v).add(u);
    } public void printGraph() {
        for (int i = 1; i <= V; i++) {
            System.out.print(i + " -> ");
            for (int node : adjList.get(i)) {
                System.out.print(node + " ");
            }
            System.out.println();
        }
    } public static void main(String[] args) {
        Tugas2_StrukturData2026_AdjacencyList g =
            new Tugas2_StrukturData2026_AdjacencyList(6);
        g.addEdge(1, 2);
        g.addEdge(1, 3);
        g.addEdge(1, 4);
        g.addEdge(2, 3);
        g.addEdge(2, 6);
        g.addEdge(5, 6);
        g.printGraph();
    }
}
