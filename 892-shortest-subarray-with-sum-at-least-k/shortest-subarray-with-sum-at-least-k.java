class Solution {
    public int shortestSubarray(int[] nums, int k) {
       // first we have to find out teh prefix sum as well as  when we find out the prefix sum then as per the ele of the prefix sum we hva to maintain the increaseing monotonic queue as pre the monotic queje if the ele are the greather than the k then we have to staet the srink of the  and the first elel one by one we have to remove from the queue 
        // this is the through process of this question 
        int n = nums.length;
        int sum = 0;
        int min = Integer.MAX_VALUE;
        long prefix_Sum[] = new long[n];
        prefix_Sum [0]  = nums[0];
      

        for(int i = 1;i<n;i++){
        prefix_Sum[i] = prefix_Sum[i-1]+nums[i];
        }
        Deque<Integer> dq = new LinkedList<>();
        // then we have to maintain the increasing monotonic queue
        for(int i = 0;i<n;i++){
          if(prefix_Sum[i]>=k){
            min = Math.min(min,i+1);

          }
          // we have to maintain the shrinking part 

            while( !dq.isEmpty() && prefix_Sum[i]-prefix_Sum[dq.getFirst()]>=k){
           
            min =  Math.min(min,i-dq.getFirst());

            dq.pollFirst();
            }

         while(!dq.isEmpty() && prefix_Sum[dq.getLast()]>=prefix_Sum[i] ){
            dq.pollLast();
         
         }
           dq.addLast(i);

       

            }
        
        return min==Integer.MAX_VALUE?-1:min;
        }
}