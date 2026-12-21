public class Dec20 {
    public static void main(String[] args) {
        int[] nums = new int[]{1, 2, 3};
        System.out.println(subArrayRanges(nums));
    }
    public static long subArrayRanges(int[] nums) {
      int n = nums.length;
      long res = 0;
      for(int i = 0;i < n;i++){
        int mini = nums[i];
        int maxi = nums[i];
        for(int j = i;j < n;j++){
            mini = Math.min(mini, nums[j]);
            maxi = Math.max(maxi, nums[j]);
            res += maxi - mini;
        }
      }
      return res;
    }
}
