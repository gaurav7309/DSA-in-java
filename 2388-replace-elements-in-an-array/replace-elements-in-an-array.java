class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        int n = nums.length;
        ///n keeping the lele of the operation in the hashmap with both key become the operations[0] ans teh pair become the operation[1] value each of the time we have to look that whether the nums[i] is present in the map is the present then then nums[i] va;ur replace with the operation[1] value
         /// of not present then we do'ne do any thing just keeping assitej
         var mp = new HashMap<Integer,Integer>();
         for(int i = operations.length-1;i>=0;i--){
            mp.put(operations[i][0],mp.getOrDefault(operations[i][1],operations[i][1]));
            
            
         }
         int m = operations.length;
         int use = 0;
        while(use<n){
            int curr = nums[use];
            if(mp.containsKey(curr)){
                nums[use] = mp.get(curr);
               
            }
           
            use++;
         }
       return nums; 
          
     }
}