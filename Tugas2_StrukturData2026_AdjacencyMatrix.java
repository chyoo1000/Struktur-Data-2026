public class Tugas2_StrukturData2026_AdjacencyMatrix {
    private int[][] matrix;
    private int V;
    public Tugas2_StrukturData2026_AdjacencyMatrix(int V) {
        this.V = V;
        matrix = new int[V + 1][V + 1];
    } public void addEdge(int u, int v) {
        matrix[u][v] = 1;
        matrix[v][u] = 1;
    } public void printMatrix() {
        System.out.println("Adjacency Matrix:");
        for (int i = 1; i <= V; i++) {
            for (int j = 1; j <= V; j++) {
                System.out.print(matrix[i][j] + " ");
            }
            System.out.println();
        }
    } public static void main(String[] args) {
        Tugas2_StrukturData2026_AdjacencyMatrix g =
            new Tugas2_StrukturData2026_AdjacencyMatrix(6);
        g.addEdge(1, 2);
        g.addEdge(1, 3);
        g.addEdge(1, 4);
        g.addEdge(2, 3);
        g.addEdge(2, 6);
        g.addEdge(5, 6);
        g.printMatrix();
    }
}
