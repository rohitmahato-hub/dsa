public class Dec12 {
    public static void main(String[] args) {
        int[] nums = new int[]{-4, -2, -1, -3};
        System.out.println(maxProduct(nums));
    }
    public static long maxProduct(int[] nums) {
        long a = 0;
        long b = 0;
        
        for (int num : nums) {
            long val = Math.abs(num);
            if (val > a) {
                b = a;
                a = val;
            } else if (val > b) {
                b = val;
            }
        }
        return a * b * 100000L;
    }
}
