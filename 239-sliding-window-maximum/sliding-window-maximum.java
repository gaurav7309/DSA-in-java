class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {
        int n = nums.length;
        Deque<Integer> dq = new LinkedList<>();

        // then we have to make the one monotonic queue
       int [] arr= new int[n-k+1];
       int use = 0;
        for(int i = 0;i<n;i++){
            if(!dq.isEmpty() && dq.getFirst()<=i-k){
                dq.pollFirst();
            }
            while(!dq.isEmpty() && nums[dq.getLast()]<nums[i]){
                dq.pollLast();
            }
            dq.offerLast(i);
            if(i>=k-1){
                arr[use++] = nums[dq.getFirst()];
            }
        }
     return arr;
    }
}