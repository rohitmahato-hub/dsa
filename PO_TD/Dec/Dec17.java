public class Dec17{
    public static void main(String[] args) {
        int[] nums = new int[]{9, 7, 5, 10, 1};
        System.out.println(longestArithmetic(nums));
    }
    public static int longestArithmetic(int[] nums) {
        int n = nums.length;
        if (n <= 3) return n;

        int[] L = new int[n];
        int[] R = new int[n];

        L[0] = 1;
        L[1] = 2;
        int ans = 2;
        for (int i = 2; i < n; i++) {
            if (nums[i] - nums[i - 1] == nums[i - 1] - nums[i - 2]) {
                L[i] = L[i - 1] + 1;
            } else {
                L[i] = 2;
            }
            ans = Math.max(ans, L[i]);
        }

        R[n - 1] = 1;
        R[n - 2] = 2;
        for (int i = n - 3; i >= 0; i--) {
            if (nums[i + 1] - nums[i] == nums[i + 2] - nums[i + 1]) {
                R[i] = R[i + 1] + 1;
            } else {
                R[i] = 2;
            }
        }

        for (int i = 0; i < n; i++) {
            if (i > 0) {
                ans = Math.max(ans, L[i - 1] + 1);
            }
            if (i < n - 1) {
                ans = Math.max(ans, R[i + 1] + 1);
            }
            if (i > 0 && i < n - 1 && (nums[i + 1] - nums[i - 1]) % 2 == 0) {
                int d = (nums[i + 1] - nums[i - 1]) / 2;

                int leftLen = 1;
                if (i >= 2 && nums[i - 1] - nums[i - 2] == d) {
                    leftLen = L[i - 1];
                }

                int rightLen = 1;
                if (i + 2 < n && nums[i + 2] - nums[i + 1] == d) {
                    rightLen = R[i + 1];
                }

                ans = Math.max(ans, leftLen + 1 + rightLen);
            }
        }

        return ans;
    }
}