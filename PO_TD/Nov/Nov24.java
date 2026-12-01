public class Nov24 {
    public static void main(String[] args) {
       int[] nums = {1,2,1,2,1,1,1};
       System.out.println(maxLength(nums));
    }
    public static int maxLength(int[] nums) {
        int n = nums.length;
        int maxVal = 0;
        int totalLcm = 1;

        for (int num : nums) {
            maxVal = Math.max(maxVal, num);
            totalLcm = lcm(totalLcm, num);
        }
        int maxProductLimit = totalLcm * maxVal;
        int maxLen = 0;

        for (int i = 0; i < n; i++) {
            int prod = 1;
            int g = 0;
            int l = 1;

            for (int j = i; j < n; j++) {
                prod *= nums[j];
                if (prod > maxProductLimit) {
                    break;
                }

                g = gcd(g, nums[j]);
                l = lcm(l, nums[j]);

                if (prod == l * g) {
                    maxLen = Math.max(maxLen, j - i + 1);
                }
            }
        }

        return maxLen;
    }

    private static int gcd(int a, int b) {
        while (b != 0) {
            int temp = b;
            b = a % b;
            a = temp;
        }
        return a;
    }

    private static int lcm(int a, int b) {
        return (a / gcd(a, b)) * b;
    }
}
