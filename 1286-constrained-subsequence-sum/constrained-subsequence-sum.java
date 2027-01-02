class Solution {
    public int constrainedSubsetSum(int[] nums, int k) {
        int n = nums.length;
        int sum = nums[0];
        Deque<Integer> dq = new LinkedList<>();
        for(int i = 0;i<n;i++){
            // here we are the removed the extra window ele then we are the removind the ele from the first 
            while(!dq.isEmpty() && dq.getFirst()<i-k){
            dq.pollFirst();
        }
        if(!dq.isEmpty() && nums[dq.getFirst()]>0){
            nums[i] = nums[i]+nums[dq.getFirst()];
        }
        sum = Math.max(sum,nums[i]);
        
        // maintain the decreasing monotonic queue;
        while(!dq.isEmpty() && nums[dq.getLast()]<nums[i]){
            dq.pollLast();
        }
        dq.addLast(i);
        
        }
        return sum;
    }
}