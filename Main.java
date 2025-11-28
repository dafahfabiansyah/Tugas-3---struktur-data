import java.util.*;

public class Main {
    
    // Graf menggunakan HashMap
    static Map<String, List<String>> graph = new HashMap<>();
    
    // Inisialisasi graf dengan 8 node
    static void buatGraf() {
        graph.put("a1", Arrays.asList("a2", "a3"));
        graph.put("a2", Arrays.asList("a4", "a5"));
        graph.put("a3", Arrays.asList("a6"));
        graph.put("a4", Arrays.asList("a7"));
        graph.put("a5", Arrays.asList("a8"));
        graph.put("a6", new ArrayList<>());
        graph.put("a7", new ArrayList<>());
        graph.put("a8", new ArrayList<>());
    }
    
    // DEPTH-FIRST SEARCH (DFS)
    static void dfs(String start, String target) {
        System.out.println("\n===== DFS - PENCARIAN " + target + " =====");
        
        Stack<String> stack = new Stack<>();
        Set<String> visited = new HashSet<>();
        
        stack.push(start);
        int langkah = 1;
        
        while (!stack.isEmpty()) {
            String node = stack.pop();
            
            if (visited.contains(node)) continue;
            
            visited.add(node);
            System.out.println("Langkah " + langkah++ + ": Kunjungi " + node);
            
            if (node.equals(target)) {
                System.out.println(">>> TARGET DITEMUKAN! <<<\n");
                return;
            }
            
            // Tambahkan tetangga ke stack
            List<String> tetangga = graph.getOrDefault(node, new ArrayList<>());
            for (int i = tetangga.size() - 1; i >= 0; i--) {
                if (!visited.contains(tetangga.get(i))) {
                    stack.push(tetangga.get(i));
                }
            }
        }
        
        System.out.println("Target tidak ditemukan!\n");
    }
    
    // BREADTH-FIRST SEARCH (BFS)
    static void bfs(String start, String target) {
        System.out.println("\n===== BFS - PENCARIAN " + target + " =====");
        
        Queue<String> queue = new LinkedList<>();
        Set<String> visited = new HashSet<>();
        
        queue.add(start);
        visited.add(start);
        int langkah = 1;
        
        while (!queue.isEmpty()) {
            String node = queue.poll();
            
            System.out.println("Langkah " + langkah++ + ": Kunjungi " + node);
            
            if (node.equals(target)) {
                System.out.println(">>> TARGET DITEMUKAN! <<<\n");
                return;
            }
            
            // Tambahkan tetangga ke queue
            List<String> tetangga = graph.getOrDefault(node, new ArrayList<>());
            for (String t : tetangga) {
                if (!visited.contains(t)) {
                    queue.add(t);
                    visited.add(t);
                }
            }
        }
        
        System.out.println("Target tidak ditemukan!\n");
    }
    
    // MAIN PROGRAM
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        // Buat graf
        buatGraf();
        
        // Tampilkan struktur graf
        System.out.println("========== STRUKTUR GRAF ==========");
        System.out.println("           a1");
        System.out.println("          /  \\");
        System.out.println("        a2    a3");
        System.out.println("       / \\     \\");
        System.out.println("     a4   a5    a6");
        System.out.println("    /      \\");
        System.out.println("  a7        a8");
        System.out.println("===================================\n");
        
        // Input dari user
        System.out.print("Masukkan node yang dicari (a1-a8): ");
        String target = input.nextLine();
        
        System.out.print("Mulai dari node (tekan Enter untuk a1): ");
        String start = input.nextLine();
        if (start.isEmpty()) start = "a1";
        
        // Jalankan DFS
        dfs(start, target);
        
        // Jalankan BFS
        bfs(start, target);
        
        input.close();
    }
}