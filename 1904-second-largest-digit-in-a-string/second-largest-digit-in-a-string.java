class Solution {
    public int secondHighest(String s) {
       PriorityQueue<Integer> pq = new PriorityQueue<>(Collections.reverseOrder());
       HashSet<Integer> hs = new HashSet<>();
       for(int i = 0;i<s.length();i++){
        if(s.charAt(i)>='0' && s.charAt(i)<='9'){
         hs.add(s.charAt(i)-'0');
        }

       }
       // remove the first ele form the queue and then the  the second peek ele become o=our and if it is exist
       pq.addAll(hs);
       if(pq.size()<2){
        return -1;
       }
       pq.poll();
      return pq.poll();
    }
}