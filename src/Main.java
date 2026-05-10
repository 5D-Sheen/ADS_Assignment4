
public class Main {
    public static void main(String[] args) {
        // Task 3
        Graph g = new Graph();
        for (String v : new String[]{"A","B","C","D","E","F","G"}) g.addVertex(v);
        g.addEdge("A","C"); g.addEdge("A","B"); g.addEdge("A","D");
        g.addEdge("B","C"); g.addEdge("B","E"); g.addEdge("B","G");
        g.addEdge("C","D");
        g.addEdge("E","G"); g.addEdge("E","F");
        g.addEdge("F","G");

        // cal dfs method
        g.dfsMethod("A");
        // call bfs method
        g.bfsMethod("A");


        // Task 5: Dijkstra
        WeightedGraph wg = new WeightedGraph();

        // add all cities
        wg.addVertex("Edinburgh");
        wg.addVertex("Stirling");
        wg.addVertex("Glasgow");
        wg.addVertex("Perth");
        wg.addVertex("Dundee");

        // add all roads with distances
        wg.addEdge("Edinburgh", "Stirling", 50);
        wg.addEdge("Edinburgh", "Glasgow",  70);
        wg.addEdge("Edinburgh", "Perth",   100);
        wg.addEdge("Stirling",  "Glasgow",  50);
        wg.addEdge("Stirling",  "Perth",    40);
        wg.addEdge("Perth",     "Dundee",   60);

        // using dijkstra method
        wg.dijkstra("Edinburgh");
    }
}
