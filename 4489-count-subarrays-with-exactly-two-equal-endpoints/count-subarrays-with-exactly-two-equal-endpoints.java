class Solution {
    public int countSubarrays(int[] nums) {
      int n = nums.length;
       int start   = 0;
        var mp =  new LinkedHashMap<Integer,Integer>();
        int ans = 0;
        for(int end = 0;end<n && start<n;end++){
        
              // then we hace to reomove the first ele from the map  because this si teh linked amo so it is removed that ele which comees first removes also the first not all the pfreqhency
               int val = nums[end];
                if(mp.containsKey(val)){
                    ans++;
                }
                mp.put(val,end);
        
        
    }
        return ans;
}
}