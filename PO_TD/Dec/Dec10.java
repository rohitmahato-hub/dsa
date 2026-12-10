import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class Dec10{
    public static void main(String[] args) {
        int[] nums = new int[]{1, 2, 4, 6};
        int[][] operations = new int[][]{{1, 3}, {4, 7}, {6, 1}};
        System.out.println(Arrays.toString(arrayChange(nums, operations)));
    }
     public static int[] arrayChange(int[] nums, int[][] operations) {
        Map<Integer, Integer> pos = new HashMap<>();
        int n = nums.length;
        int m = operations.length;
        for(int i = 0;i<n;i++){
           pos.put(nums[i], i);
        }
        for(int i = 0;i<m;i++){
            int oldVal = operations[i][0];
            int newVal = operations[i][1];
            int idx = pos.remove(oldVal);
            nums[idx] = newVal;
            pos.put(newVal,idx);
        }
        return nums;
    }
}