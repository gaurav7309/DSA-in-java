class Solution {
    public double extremumRatioSum(int[] nums) {
        double  ans = 0;
        int n = nums.length;
        for(int i = 0;i<nums.length;i++){
            int min = Integer.MAX_VALUE;
            int max = Integer.MIN_VALUE;
            for(int j = i;j<n;j++){
                max = Math.max(max,nums[j]);
                min = Math.min(min,nums[j]);
                  ans+=(double)max/min;
            }
          
        }
        return ans;
    }
}
