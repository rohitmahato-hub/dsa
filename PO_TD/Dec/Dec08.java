public class Dec08 {
    public static void main(String[] args) {
       int[] nums = {2,5,3,9,5,3};
       System.out.println(minimumAverageDifference(nums));
    }
    public static int minimumAverageDifference(int[] nums) {
       int n = nums.length;
       long sum = 0;
       for(int i = 0;i<n;i++){
        sum += nums[i];
       } 
       long leftSum = 0;
       long rightSum = 0;
       long result = Integer.MAX_VALUE;
       int idx = -1;
       for(int i = 0;i<n;i++){
        leftSum += nums[i];
        rightSum = sum - leftSum;
        int n1 = i+1;
        int n2 = n - n1;
        long leftAvg = leftSum / n1;
       long rightAvg = (i == n - 1) ? 0 : rightSum / n2;
        long diff = Math.abs(leftAvg - rightAvg);
        if(result > diff){
            result = diff;
            idx = i;
        }
       }
       return idx;
    }
}
