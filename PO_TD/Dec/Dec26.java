import java.util.ArrayList;
import java.util.List;

public class Dec26 {
    public static void main(String[] args) {
        int[] bulbs = {10,30,20,10};
        System.out.println(toggleLightBulbs(bulbs));
    }
    public static List<Integer> toggleLightBulbs(int[] bulbs) {
        List<Integer> bulbList = new ArrayList<>();
        for (int bulb : bulbs) {
            bulbList.add(bulb);
        }
        return toggleLightBulbs(bulbList);
    }

    public static List<Integer> toggleLightBulbs(List<Integer> bulbs) {
     
        boolean[] isOn = new boolean[101];
        
        for (int bulb : bulbs) {
            isOn[bulb] = !isOn[bulb];
        }
        
        List<Integer> result = new ArrayList<>();
        for (int i = 1; i <= 100; i++) {
            if (isOn[i]) {
                result.add(i);
            }
        }
        
        return result;
    }
}
