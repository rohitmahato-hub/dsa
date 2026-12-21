public class Dec21 {
    public static void main(String[] args) {
        String s1 = "internationalization";
        String s2 = "i18n";
        System.out.println(possiblyEquals(s1,s2));
    }
    private static boolean[][][] visited;

    public static boolean possiblyEquals(String s1, String s2) {
        int n1 = s1.length();
        int n2 = s2.length();
        visited = new boolean[n1 + 1][n2 + 1][2000];
        return dfs(0, 0, 0, s1.toCharArray(), s2.toCharArray());
    }

    private static boolean dfs(int i, int j, int diff, char[] s1, char[] s2) {
        int n1 = s1.length, n2 = s2.length;
        if (i == n1 && j == n2) {
            return diff == 0;
        }

        if (visited[i][j][diff + 1000]) {
            return false;
        }
        visited[i][j][diff + 1000] = true;

        if (diff == 0 && i < n1 && j < n2 && !Character.isDigit(s1[i]) && !Character.isDigit(s2[j])) {
            if (s1[i] == s2[j]) {
                return dfs(i + 1, j + 1, 0, s1, s2);
            }
            return false;
        }
        if (diff > 0 && j < n2) {
            if (!Character.isDigit(s2[j])) {
                if (dfs(i, j + 1, diff - 1, s1, s2)) return true;
            }
        }
        if (diff < 0 && i < n1) {
            if (!Character.isDigit(s1[i])) {
                if (dfs(i + 1, j, diff + 1, s1, s2)) return true;
            }
        }
        
        if (diff <= 0 && i < n1 && Character.isDigit(s1[i])) {
            int val = 0;
            for (int k = i; k < n1 && Character.isDigit(s1[k]); k++) {
                val = val * 10 + (s1[k] - '0');
                if (dfs(k + 1, j, diff + val, s1, s2)) return true;
            }
        }

        if (diff >= 0 && j < n2 && Character.isDigit(s2[j])) {
            int val = 0;
            for (int k = j; k < n2 && Character.isDigit(s2[k]); k++) {
                val = val * 10 + (s2[k] - '0');
                if (dfs(i, k + 1, diff - val, s1, s2)) return true;
            }
        }

        return false;
    }
}
