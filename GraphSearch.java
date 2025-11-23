import java.util.*;

public class GraphSearch {
    private Map<String, List<String>> graph;

    public GraphSearch() {
        graph = new HashMap<>();
        
        graph.put("a1", Arrays.asList("a2", "a3"));
        graph.put("a2", Arrays.asList("a1", "a4", "a5"));
        graph.put("a3", Arrays.asList("a1", "a6"));
        graph.put("a4", Arrays.asList("a2", "a7"));
        graph.put("a5", Arrays.asList("a2", "a8"));
        graph.put("a6", Arrays.asList("a3"));
        graph.put("a7", Arrays.asList("a4"));
        graph.put("a8", Arrays.asList("a5"));
    }

    // DFS - Pencarian Kedalaman
    public boolean cariDFS(String start, String target) {
        Set<String> visited = new HashSet<>();
        System.out.println("DFS mulai dari " + start + " cari " + target);
        
        return dfs(start, target, visited);
    }

    private boolean dfs(String current, String target, Set<String> visited) {
        System.out.println("DFS kunjungi: " + current);

        if (current.equals(target)) {
            System.out.println("*** DITEMUKAN: " + target + " ***");
            return true;
        }

        visited.add(current);
        
        List<String> neighbors = graph.getOrDefault(current, Collections.emptyList());

        for (String neighbor : neighbors) {
            if (!visited.contains(neighbor)) {
                if (dfs(neighbor, target, visited)) {
                    return true;
                }
            }
        }
        
        return false;
    }

    // BFS - Pencarian Melebar
    public boolean cariBFS(String start, String target) {
        Queue<String> queue = new LinkedList<>();
        Set<String> visited = new HashSet<>();

        System.out.println("\nBFS mulai dari " + start + " cari " + target);

        queue.add(start);
        visited.add(start);

        while (!queue.isEmpty()) {
            String current = queue.poll();
            System.out.println("BFS kunjungi: " + current);

            if (current.equals(target)) {
                System.out.println("*** DITEMUKAN: " + target + " ***");
                return true;
            }

            List<String> neighbors = graph.getOrDefault(current, Collections.emptyList());
            for (String neighbor : neighbors) {
                if (!visited.contains(neighbor)) {
                    visited.add(neighbor);
                    queue.add(neighbor);
                }
            }
        }
        
        System.out.println("*** TIDAK DITEMUKAN: " + target + " ***");
        return false;
    }

    public static void main(String[] args) {
        GraphSearch search = new GraphSearch();
        
        search.cariDFS("a1", "a7");
        search.cariBFS("a1", "a7");
    }
}