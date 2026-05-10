import java.util.*;

public class Graph {
    private Map<String, List<String>> adj = new LinkedHashMap<>();

    public void addVertex(String v) {
        // putIfAbsent means: "only add this key if it doesn't already exist"
        // new ArrayList<>() creates an empty list to hold this node's neighbors
        adj.putIfAbsent(v, new ArrayList<>());
        // e.g. after addVertex("A") → the map looks like: { "A": [] }
    }

    public void addEdge(String u, String v) {
        adj.get(u).add(v);
        adj.get(v).add(u);
    }

    // DFS : LIFO behavior using stack through recursion
    public void dfsMethod(String start) {
        // Set means: no duplicates allowed (each node appears once)
        Set<String> visited = new LinkedHashSet<>();

        // start recursion from the start node
        dfs(start, visited);

        // printing the visited nodes in the order
        System.out.println("DFS: " + visited);
    }

    // v = the node we currently at , visited = the shared set tracking all visited nodes so far
    private void dfs(String v, Set<String> visited) {
        // current node -> visited. put it in the tracking set
        visited.add(v);

        // adj.get(v) → get the neighbor list of current node v, e.g. v= "A" -> ["C", "B", "D"]
        for (String neighbor : adj.get(v)) {

            // if neighbors of the node not visited (checks, have we visited this neighbor before?)
            if (!visited.contains(neighbor)) {

                // Not visited yet → go deeper into this neighbor
                dfs(neighbor, visited);
                // when dfs(neighbor) returns, then we continue the for loop with the next neighbor
            }
        }
    }

    // BFS FIFO behaviour using queue
    public void bfsMethod(String start) {
        //  LinkedHashSet to track visited nodes
        Set<String> visited = new LinkedHashSet<>();
        //  to use the FIFO (the order of the visited nodes)
        Queue<String> queue = new LinkedList<>();

        // mark start as visited (put it in the visited set), and add it to the queue
        visited.add(start);
        queue.add(start);


        while (!queue.isEmpty()) {
            // remove the node from the front of the queue
            String v = queue.poll(); // e.g. first iteration: v = "A", queue is now []

            // adj.get(v) → get v's neighbor list
            // e.g. if v = "A", neighbors are ["C", "B", "D"]
            for (String neighbor : adj.get(v)) {

                // only process this neighbor if we haven't visited yet
                if (!visited.contains(neighbor)) {
                    // mark it visited
                    visited.add(neighbor);
                    // add it to the back of the queue, it will be visited after all currently ones
                    // e.g. after processing A: queue = [C, B, D]
                    queue.add(neighbor);
                }
            }
            // after the for loop: all of v's unvisited neighbors are now in the queue, and we loop back to poll() the next one
        }

        // queue is empty -> all nodes have been visited
        System.out.println("BFS: " + visited);
    }
}
