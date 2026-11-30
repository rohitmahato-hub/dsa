public class Nov22 {
    public static void main(String[] args) {
        String s = "aaabbb";
        System.out.println(checkString(s));
    }
    public static boolean checkString(String s) {
        for(int i = 0;i<s.length()-1;i++){
            if(s.charAt(i) == 'b' && s.charAt(i+1) == 'a'){
                return false;
            }
        }
        return true;
    }
}
