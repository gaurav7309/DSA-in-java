class Solution {
    public int longestNiceSubarray(int[] nums) {
        int n  = nums.length;
    
        int max = Integer.MIN_VALUE;
        for(int i = 0;i<n;i++)
{           int mass = 0;

        for(int j = i;j<n;j++){
           if((mass & nums[j])==0){
            mass|=nums[j];
           } 
           else{
            break;
           }
           max = Math.max(max, j-i+1);
        } 
           
    }
     return max;  
}
}