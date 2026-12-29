class Solution {
    public long maximumSubarraySum(int[] nums, int k) {
        int n = nums.length;
        long max  = Integer.MIN_VALUE;
        var mp = new HashMap<Integer,Integer>();
        Deque<Integer> dq = new LinkedList<>();
        // each  of the time we have to keep the ele in the hashmap as well as the dq in between the hashmap while keeping the ele  we have to attention if the size of teh hashMap is the k then we have to update out sum  this is the process behind it 
        long sum = 0;
        for(int i = 0;i<n;i++){
        sum+=nums[i];
        mp.put(nums[i],mp.getOrDefault(nums[i],0)+1);
        dq.offerLast(nums[i]);

         if(mp.size()==k && dq.size()==k){
            max = Math.max(max,sum);
            int ele = dq.pollFirst();

            sum = sum-ele;
            mp.put(ele,mp.get(ele)-1);
            if(mp.get(ele)==0){
                mp.remove(ele);

            }
          
         }
         else if(dq.size()==k&& mp.size()!=k){
           int ele = dq.pollFirst();

            sum = sum-ele;
            mp.put(ele,mp.get(ele)-1);
            if(mp.get(ele)==0){
                mp.remove(ele);

            }
         }
        }
        return max==Integer.MIN_VALUE?0:max;
    }
}