public class Dec05{
    public static void main(String[] args) {
        String s = "abc";
        System.out.println(resultingString(s));
    }
    public static String resultingString(String s) {
        StringBuilder sb = new StringBuilder();

        for (char c : s.toCharArray()) {
            int len = sb.length();
            if (len > 0 && isConsecutive(sb.charAt(len - 1), c)) {
                sb.deleteCharAt(len - 1); // Stack pop
            } else {
                sb.append(c);             // Stack push
            }
        }

        return sb.toString();
    }

    private static boolean isConsecutive(char a, char b) {
        int diff = Math.abs(a - b);
        return diff == 1 || diff == 25;
    }
}