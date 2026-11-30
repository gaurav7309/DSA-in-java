class Solution {
    public class pair{
        int idx;
        int val;
        pair(int idx, int val){
            this.idx = idx;
            this.val =val;
        }
    }
    public int maxResult(int[] nums, int k) {
        var pq  =  new PriorityQueue<pair>((a,b)->  
        Integer.compare(b.val,a.val));
        int ans = nums[0];
       pq.offer(new pair(0,nums[0]));
       int n = nums.length;
    //    int max = 0;
       for(int i = 1;i<n;i++){
        while(i-pq.peek().idx>k){
            pq.poll();
        }
        int max = nums[i]+pq.peek().val;
        pq.offer(new pair(i,max));
        ans  = max;
       }
       return ans;
    }
}   