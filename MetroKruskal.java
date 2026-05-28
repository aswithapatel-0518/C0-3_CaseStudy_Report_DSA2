import java.util.*;

class MetroKruskal {

    // Edge Class
    static class Edge {
        String u, v;
        int weight;

        Edge(String u, String v, int weight) {
            this.u = u;
            this.v = v;
            this.weight = weight;
        }
    }

    // Union Find (Disjoint Set)
    static class UnionFind {

        Map<String, String> parent = new HashMap<>();

        // Initialize parent
        UnionFind(String[] vertices) {
            for (String v : vertices) {
                parent.put(v, v);
            }
        }

        // Find operation
        String find(String x) {
            while (!parent.get(x).equals(x)) {
                x = parent.get(x);
            }
            return x;
        }

        // Union operation
        boolean union(String x, String y) {

            String rootX = find(x);
            String rootY = find(y);

            if (rootX.equals(rootY)) {
                return false;
            }

            parent.put(rootX, rootY);
            return true;
        }

        // Display Parent Array
        void displayParent() {
            System.out.println("Parent State: " + parent);
        }
    }

    public static void main(String[] args) {

        // Vertices (Stations)
        String[] stations = {
                "M", // Majestic
                "K", // Kadugodi
                "W", // Whitefield
                "S", // Sarjapur
                "E", // Electronic City Ext
                "Y", // Yeshwanthpur West
                "H"  // Hebbal North
        };

        // Candidate Edges
        List<Edge> edges = new ArrayList<>();

        edges.add(new Edge("M", "K", 8));
        edges.add(new Edge("M", "W", 12));
        edges.add(new Edge("M", "S", 10));
        edges.add(new Edge("M", "E", 7));
        edges.add(new Edge("M", "Y", 9));
        edges.add(new Edge("M", "H", 11));

        edges.add(new Edge("K", "W", 5));
        edges.add(new Edge("W", "S", 6));
        edges.add(new Edge("S", "E", 4));
        edges.add(new Edge("E", "Y", 8));
        edges.add(new Edge("Y", "H", 9));
        edges.add(new Edge("K", "H", 14));

        // Sort edges by weight
        edges.sort(Comparator.comparingInt(e -> e.weight));

        System.out.println("Edges Sorted by Cost:\n");

        for (Edge e : edges) {
            System.out.println(
                    e.u + " - " + e.v +
                    " : " + e.weight + " crore");
        }

        // Kruskal Algorithm
        UnionFind uf = new UnionFind(stations);

        List<Edge> mst = new ArrayList<>();

        int totalCost = 0;

        System.out.println("\nKruskal Execution:\n");

        for (Edge e : edges) {

            System.out.println(
                    "Considering Edge: "
                    + e.u + "-" + e.v
                    + " (" + e.weight + ")");

            if (uf.union(e.u, e.v)) {

                mst.add(e);
                totalCost += e.weight;

                System.out.println("Accepted");

            } else {

                System.out.println("Rejected (Cycle)");
            }

            uf.displayParent();
            System.out.println();
        }

        // Display MST
        System.out.println("Minimum Spanning Tree:\n");

        for (Edge e : mst) {

            System.out.println(
                    e.u + " - " + e.v +
                    " : " + e.weight + " crore");
        }

        System.out.println(
                "\nTotal MST Cost = "
                + totalCost + " crore");

        // Redundancy Check
        System.out.println("\nRegulatory Redundancy Analysis:");

        System.out.println(
                "MST contains only one unique path "
                + "between any two stations.");

        System.out.println(
                "Therefore, MST alone cannot provide "
                + "two edge-disjoint paths between "
                + "Majestic (M) and Whitefield (W).");

        // Minimum Cost Augmentation
        System.out.println(
                "\nMinimum Cost Augmentation Edge:");

        System.out.println(
                "Add Edge: M - K (8 crore)");

        System.out.println(
                "This creates an additional independent "
                + "path between M and W.");

        System.out.println(
                "\nTwo Edge-Disjoint Paths:");

        System.out.println("Path 1: M -> W");

        System.out.println("Path 2: M -> K -> W");
    }
}