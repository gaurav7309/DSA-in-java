class Solution {
    public int[] resultsArray(int[] nums, int k) {
        int n = nums.length;
        int [] arr = new int[ n - k + 1];
        int use = 0;
        Deque<Integer> dq  = new LinkedList<>();
        for(int i = 0;i<n;i++){
        while(!dq.isEmpty() && dq.getFirst()<=i-k){
            dq.pollFirst();
        }
        while(!dq.isEmpty() && nums[dq.getLast()]+1!=nums[i]){
         dq.clear();

        }
       dq.offerLast(i);

        if(i>=k-1){
            if(dq.size()==k){
               arr[use++] =  nums[dq.getLast()];
            }
            else{
            arr[use++] =  -1;
        
         
        }
        }
}
return arr;
 }
}