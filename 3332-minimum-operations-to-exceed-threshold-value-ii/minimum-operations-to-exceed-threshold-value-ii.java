class Solution {
    public int minOperations(int[] nums, int k) {
        int n = nums.length;
        var pq = new PriorityQueue<Long>();
        // we have to maintian the min heap and we ha e to remove the ele from the  the heamp and the insert the ele form the (min(x, y) * 2 + max(x, y)) if the ele are the greather than k then you no need to remoeve the ele from the heap 
        int c = 0;
        for(int i = 0;i<n;i++){
        pq.offer((long)nums[i]);
        // then we have to remove the two ele from the heap and the inser the one ele withh in it
        
        
        }
        while(pq.size()>=2 && pq.peek()<k){
        long x = pq.poll();
        long y = pq.poll();
        long ans= (Math.min(x, y) * 2 +Math.max(x, y));
        pq.offer(ans);
        c++;

        }
return c;
    }
}