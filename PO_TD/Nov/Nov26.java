import java.util.Arrays;

public class Nov26 {
    public static void main(String[] args) {
       int[] nums = {1,4,7,8,5};
       System.out.println(minimizeSum(nums));
    }
    public static int minimizeSum(int[] nums) {
        Arrays.sort(nums);
        int n = nums.length;
        
        int option1 = nums[n - 1] - nums[2];
        int option2 = nums[n - 3] - nums[0];
        int option3 = nums[n - 2] - nums[1];
        return Math.min(option1, Math.min(option2, option3));
    }
}
