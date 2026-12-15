class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {
        int [] ans  = new int[nums.length-k+1];
        var dq  = new ArrayDeque<Integer>();
        // int i = 0;
        int use = 0;
        for(int i = 0;i<nums.length;i++){
            while(!dq.isEmpty() && dq.peekFirst()<=i-k){
                dq.removeFirst();
            }
            while(!dq.isEmpty() && nums[dq.peekLast()]<nums[i]){
                dq.removeLast();
            }
            dq.addLast(i);
            if(i>=k-1){
                ans[use++] = nums[dq.peekFirst()];
            }

        }
        return ans;
    }
}