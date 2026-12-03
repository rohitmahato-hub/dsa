import java.util.Arrays;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Dec02 {
    public static void main(String[] args) {
       String s = "dcab";
       int[][] pairs = {{0,3},{1,2}}; 
    System.out.println(smallestStringWithSwaps(s, pairs));
    }
     public  static String smallestStringWithSwaps(String s, int[][] pairs) {
        int n = s.length();
        DSU dsu = new DSU(n);
        for (int[] pair : pairs) {
            dsu.union(pair[0], pair[1]);
        }
        Map<Integer, List<Integer>> components = new HashMap<>();
        for (int i = 0; i < n; i++) {
            int root = dsu.find(i);
            components.computeIfAbsent(root, k -> new ArrayList<>()).add(i);
        }
        char[] res = new char[n];
        for (List<Integer> indices : components.values()) {
            List<Character> chars = new ArrayList<>();
            for (int idx : indices) {
                chars.add(s.charAt(idx));
            }
            Collections.sort(chars);
            for (int i = 0; i < indices.size(); i++) {
                res[indices.get(i)] = chars.get(i);
            }
        }
        
        return new String(res);
    }
}

class DSU {
    int[] parent;
    int[] rank;
    
    public DSU(int n) {
        parent = new int[n];
        rank = new int[n];
        for (int i = 0; i < n; i++) parent[i] = i;
    }
    
    public int find(int x) {
        if (parent[x] != x) {
            parent[x] = find(parent[x]); 
        }
        return parent[x];
    }
    
    public void union(int x, int y) {
        int rootX = find(x);
        int rootY = find(y);
        if (rootX != rootY) {
            if (rank[rootX] < rank[rootY]) {
                parent[rootX] = rootY;
            } else if (rank[rootX] > rank[rootY]) {
                parent[rootY] = rootX;
            } else {
                parent[rootY] = rootX;
                rank[rootX]++;
            }
        }
    }
}
