class Solution {
    public int longestNiceSubarray(int[] nums) {
        int n = nums.length;
        int max  = Integer.MIN_VALUE;
        int mass = 0;
        int start = 0;
        for(int end = 0;end<n;end++){
             while((mass&nums[end])!=0 && start<end){
                    
                    mass^=nums[start];
                    start+=1;
                }
            
            
              if((mass&nums[end])==0){
                mass|=nums[end];
            }
            max= Math.max(max,end-start+1);
        }
 return max;
    }
}