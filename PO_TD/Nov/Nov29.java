import java.util.Arrays;

public class Nov29 {
    public static void main(String[] args) {
        int n = 3;
       int[][] restrictions = {{0,1}};
       int[][] requests = {{0,2},{2,1}};
       System.out.println(Arrays.toString(friendRequests(n, restrictions, requests)));
    }
    private static int[] parent;
    private static int[] rank;

    public static boolean[] friendRequests(int n, int[][] restrictions, int[][] requests) {
        parent = new int[n];
        rank = new int[n];
        for (int i = 0; i < n; i++) {
            parent[i] = i;
        }

        boolean[] result = new boolean[requests.length];

        for (int i = 0; i < requests.length; i++) {
            int rootU = find(requests[i][0]);
            int rootV = find(requests[i][1]);
            if (rootU == rootV) {
                result[i] = true;
                continue;
            }
            boolean canMerge = true;
            for (int[] res : restrictions) {
                int rootX = find(res[0]);
                int rootY = find(res[1]);

                if ((rootX == rootU && rootY == rootV) ||
                    (rootX == rootV && rootY == rootU)) {
                    canMerge = false;
                    break;
                }
            }
            if (canMerge) {
                union(rootU, rootV);
                result[i] = true;
            } else {
                result[i] = false;
            }
        }

        return result;
    }
    private static int find(int x) {
        if (parent[x] != x) {
            parent[x] = find(parent[x]);
        }
        return parent[x];
    }
    private static void union(int rootX, int rootY) {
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
