class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
       var mp = new HashMap<Integer,Integer>();
       int n = bulbs.size() ;
       for(int i = 0;i<n;i++){
        mp.put(bulbs.get(i),mp.getOrDefault(bulbs.get(i),0)+1);


       }
    var arr = new ArrayList<Integer>();
       // then we have tochecl for the evne and the odd no frequency of the ele then we have to  if the ele are the odd then we have to take that ele other wise don;t take that 
       for(int ele : mp.keySet()){
        if(mp.get(ele)%2==1){
           arr.add(ele);
        }
       }
       Collections.sort(arr);
       return arr;
    }
}