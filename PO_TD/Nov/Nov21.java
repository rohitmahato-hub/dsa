import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Nov21 {
    public static void main(String[] args) {
        int[] parent = {-1,0,0,1,1,1};
        String s = "abaabc"; 
        System.out.println(Arrays.toString(findSubtreeSizes(parent, s)));
    }
    public static int[] findSubtreeSizes(int[] parent, String s) {
        int n = parent.length;
        List<List<Integer>> adj = new ArrayList<>(n);
        for (int i = 0; i < n; i++) adj.add(new ArrayList<>());
        for (int i = 1; i < n; i++) adj.get(parent[i]).add(i);

        int[] size = new int[n];
        Arrays.fill(size, 1);

        int[] lastSeen = new int[26];
        Arrays.fill(lastSeen, -1);

        dfs(0, adj, parent, s, lastSeen, size);
        return size;
    }

    private static void dfs(int u, List<List<Integer>> adj, int[] parent, String s, int[] lastSeen, int[] size) {
        int c = s.charAt(u) - 'a';
        int prev = lastSeen[c];
        int newParent = (prev != -1) ? prev : parent[u];

        lastSeen[c] = u;
        for (int v : adj.get(u)) {
            dfs(v, adj, parent, s, lastSeen, size);
        }
        lastSeen[c] = prev;

        if (newParent != -1) {
            size[newParent] += size[u];
        }
    }
}
