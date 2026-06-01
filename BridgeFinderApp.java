import java.util.*;

public class BridgeFinderApp {

    static class BridgeFinder {
        Map<String, List<String>> adj;
        Map<String, Integer> disc = new HashMap<>();
        Map<String, Integer> low = new HashMap<>();
        List<String[]> bridges = new ArrayList<>();
        int timer = 0;

        BridgeFinder(Map<String, List<String>> adj) {
            this.adj = adj;
        }

        List<String[]> findBridges(String start) {
            dfs(start, null);
            return bridges;
        }

        void dfs(String u, String parent) {
            disc.put(u, timer);
            low.put(u, timer);
            timer++;

            for (String v : adj.getOrDefault(u, new ArrayList<>())) {
                if (v.equals(parent)) continue;

                if (!disc.containsKey(v)) {
                    dfs(v, u);

                    // update low
                    low.put(u, Math.min(low.get(u), low.get(v)));

                    // check bridge
                    if (low.get(v) > disc.get(u)) {
                        bridges.add(new String[]{u, v});
                    }

                } else {
                    // back edge
                    low.put(u, Math.min(low.get(u), disc.get(v)));
                }
            }
        }
    }

    // Helper to add undirected edge
    static void addEdge(Map<String, List<String>> adj, String u, String v) {
        adj.computeIfAbsent(u, k -> new ArrayList<>()).add(v);
        adj.computeIfAbsent(v, k -> new ArrayList<>()).add(u);
    }

    public static void main(String[] args) {

        Map<String, List<String>> adj = new HashMap<>();

        // ---- Example Graph (9 substations, 12 edges) ----
        addEdge(adj, "S", "P");
        addEdge(adj, "S", "K");
        addEdge(adj, "K", "B");
        addEdge(adj, "B", "R");
        addEdge(adj, "R", "J");
        addEdge(adj, "J", "D");
        addEdge(adj, "D", "P");
        addEdge(adj, "P", "G");
        addEdge(adj, "G", "V");
        addEdge(adj, "V", "R");
        addEdge(adj, "K", "R");
        addEdge(adj, "B", "J");

        BridgeFinder bf = new BridgeFinder(adj);

        List<String[]> bridges = bf.findBridges("S");

        System.out.println("Bridges in the grid:");
        for (String[] e : bridges) {
            System.out.println(e[0] + " - " + e[1]);
        }

        // Cost calculation
        int costPerBridge = 50;
        int totalCost = bridges.size() * costPerBridge;

        System.out.println("Total bridges: " + bridges.size());
        System.out.println("Total cost to fix (₹ crore): " + totalCost);
    }
}
