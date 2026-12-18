public class Dec18{
    public static void main(String[] args) {
        int[] nums = new int[]{3, 1, 4};
        int[] cost = new int[]{4, 6, 6};
        int k = 1;
        System.out.println(minimumCost(nums, cost, k));
    }
    public static long minimumCost(int[] nums, int[] cost, int k) {
        int n = nums.length;

        long[] prefNums = new long[n + 1];
        long[] prefCost = new long[n + 1];

        for (int i = 0; i < n; i++) {
            prefNums[i + 1] = prefNums[i] + nums[i];
            prefCost[i + 1] = prefCost[i] + cost[i];
        }

        long[] dp = new long[n + 1];
        dp[n] = 0;

        for (int l = n - 1; l >= 0; l--) {
            long minCost = Long.MAX_VALUE;

            long suffixCost = prefCost[n] - prefCost[l];
            long kPenalty = (long) k * suffixCost;

            for (int r = l; r < n; r++) {
                long subCost = prefNums[r + 1] * (prefCost[r + 1] - prefCost[l]);

                long total = subCost + kPenalty + dp[r + 1];

                if (total < minCost) {
                    minCost = total;
                }
            }

            dp[l] = minCost;
        }

        return dp[0];
    }
}