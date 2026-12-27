public class Dec25 {
    public static void main(String[] args) {
        int n = 1;
        int presses = 1;
        System.out.println(flipLights(n, presses));
    }
    public static int flipLights(int n, int presses) {
        if(presses == 0) return 1;
        if(n == 1) return 2;
        if(n == 2) return (presses == 1) ?3 :4;
        //n >= 3 cases
        if(presses == 1) return 4;
        if(presses == 2) return 7;
        return 8;
    }
}
