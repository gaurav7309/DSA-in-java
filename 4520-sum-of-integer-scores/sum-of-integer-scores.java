class Solution {
    public int scoresSum(int[] nums) {
        int n = nums.length;
       int sum = 0;
        for(int i = 0;i<n;i++){
            int ele  = nums[i];
             var mp = new HashMap<Integer,Integer>();
     while(ele!=0){
         mp.put(ele%10,mp.getOrDefault(ele%10,0)+1);
         ele/=10;
     }
            for(int el:mp.keySet()){
                if(mp.get(el)>1){
                   sum+=mp.get(el)*el; 
                }
            
            }
        }
        return sum;
        
            }
}