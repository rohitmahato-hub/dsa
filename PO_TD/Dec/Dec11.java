public class Dec11 {
    public static void main(String[] args){
        String s = "cat";
        String t = "chat";
        System.out.println(canMakeSubsequence(s, t));
    }
     public static boolean canMakeSubsequence(String s, String t) {
        int n = s.length();
        int m = t.length();
        if (n > m) return false;
        int[] pre = new int[n];
        int j = 0;
        for (int i = 0; i < n; i++) {
            while (j < m && t.charAt(j) != s.charAt(i)) {
                j++;
            }
            if (j < m) {
                pre[i] = j;
                j++;
            } else {
                pre[i] = m;
            }
        }
        if (pre[n - 1] < m) return true;
        int[] suf = new int[n];
        j = m - 1;
        for (int i = n - 1; i >= 0; i--) {
            while (j >= 0 && t.charAt(j) != s.charAt(i)) {
                j--;
            }
            if (j >= 0) {
                suf[i] = j;
                j--;
            } else {
                suf[i] = -1; 
            }
        }
        for (int i = 0; i < n; i++) {
            int left = (i == 0) ? -1 : pre[i - 1];
            int right = (i == n - 1) ? m : suf[i + 1];
            if (left + 1 < right) {
                return true;
            }
        }

        return false;
    }
}
