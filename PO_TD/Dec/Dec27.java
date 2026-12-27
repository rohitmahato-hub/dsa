public class Dec27 {
    public static void main(String[] args) {
        int timer = 60;
        System.out.println(trafficSignal(timer));
    }
    public static String trafficSignal(int timer) {
        String s = "Green";
        String o = "Orange";
        String r = "Red";
        String i = "Invalid";
        if(timer == 0){
            return s;
        }else if(timer == 30){
            return o;
        }else if(timer > 30 && timer <= 90){
            return r;
        }
        return i;
    } 
}
