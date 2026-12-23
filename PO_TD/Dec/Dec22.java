import java.util.Arrays;

public class Dec22 {
    public static void main(String[] args) {
        String s = "abc";
        int k = 2;
        System.out.println(minDeletion(s,k));
    }
    public static int minDeletion(String s, int k) {
       int[] counts = new int[26];
       for(int i = 0;i<s.length();i++){
           char c = s.charAt(i);
           counts[c-'a']++;
       } 
       Arrays.sort(counts);
       int ans = 0;
       for(int i = 0;i<26-k;i++){
         ans += counts[i];
       }
       return ans;
    }
}
