import java.util.*;

public class WeightedGraph {

    //  e.g.  "Edinburgh" → [ ["Perth", 100], ["Stirling", 50], ["Glasgow", 70] ]
    private Map<String, List<Object[]>> adj = new HashMap<>();


    // add a city (node) to the graph
    public void addVertex(String v) {
        adj.putIfAbsent(v, new ArrayList<>());
    }


    // add a road (edge) between two cities with a distance (weight)
    public void addEdge(String u, String v, int weight) {
        // add v as neighbor of u, with the distance
        adj.get(u).add(new Object[]{v, weight});
        // add u as neighbor of v
        adj.get(v).add(new Object[]{u, weight});
    }


    public void dijkstra(String start) {

        // dist stores the SHORTEST known distance from start to each city
        // at the beginning we don't know any distances so everything = infinity
        Map<String, Integer> dist = new HashMap<>();
        for (String city : adj.keySet()) {
            dist.put(city, Integer.MAX_VALUE); // MAX_VALUE means "infinity"
        }
        dist.put(start, 0); // distance from start to itself = 0


        // prev stores "which city did we come FROM to reach this city?"
        // used at the end to reconstruct the path
        // e.g. prev = { "Perth":"Stirling", "Dundee":"Perth", "Stirling":"Edinburgh" }
        Map<String, String> prev = new HashMap<>();


        // PriorityQueue = a special queue that always gives you the SMALLEST item first
        // we compare by index [1] which is the distance (the int)
        // so the city with the shortest current distance gets processed first
        PriorityQueue<Object[]> pq = new PriorityQueue<>(
                Comparator.comparingInt(a -> (int) a[1])
        );

        // start with Edinburgh, distance 0, pq now has: [ ["Edinburgh", 0] ]
        pq.add(new Object[]{start, 0});


        // keep processing until no cities left in the queue
        while (!pq.isEmpty()) {

            // poll() gets the city with the SMALLEST distance
            Object[] curr = pq.poll();
            String u = (String) curr[0]; // the city name


            // look at all roads out of city u (neighbors)
            // e.g. if u = "Edinburgh", neighbors are Perth(100), Stirling(50), Glasgow(70)
            for (Object[] edge : adj.get(u)) {
                String v = (String) edge[0]; // neighbor city name
                int weight = (int) edge[1]; // road distance

                // calculate: what if we go through u to reach v?
                // newDist = distance to u  +  road from u to v
                // e.g. Edinburgh(0) + Stirling road(50) = 50
                int newDist = dist.get(u) + weight;

                // is this new path SHORTER than what we knew before?
                if (newDist < dist.get(v)) {
                    // YES — update the best known distance to v
                    dist.put(v, newDist);
                    // remember: we reached v by coming through u
                    prev.put(v, u);
                    // add v to the queue so we explore its neighbors next
                    pq.add(new Object[]{v, newDist});
                }
            }
        }
        // at this point, dist has the shortest distance to every city and prev has the path information

        // print the shortest path to Dundee
        printPath(prev, start, "Dundee");
        System.out.println("Total distance: " + dist.get("Dundee") + " miles");
    }


    // traces back through prev map to reconstruct the path
    private void printPath(Map<String, String> prev, String start, String end) {
        List<String> path = new ArrayList<>();

        // start at Dundee and keep going backwards through prev
        // e.g. Dundee → Perth → Stirling → Edinburgh → null (stop)
        for (String at = end; at != null; at = prev.get(at)) {
            path.add(at);
        }

        // path is currently backwards [Dundee, Perth, Stirling, Edinburgh]
        Collections.reverse(path); // flip it

        System.out.println("Path: " + String.join(" -> ", path));
    }
}
