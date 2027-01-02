class Solution {
    public int longestValidSubarray(int[] nums) {
        int n = nums.length;
        int max = Integer.MIN_VALUE;
        for(int i = 0;i<n;i++){
            long sum = 0;
            var st = new HashSet<Integer>();
            for(int j = i;j<n;j++){
                st.add(nums[j]);
                sum+=nums[j];
                int len  = j-i+1;
                if(sum%len==0){
                int avg = (int)(sum/len);
                
                if(!st.contains(avg)){
                max = Math.max(max,len);
                }
                }
                
            }
          
            
        }
        return max==Integer.MIN_VALUE?0:max;
    }
}