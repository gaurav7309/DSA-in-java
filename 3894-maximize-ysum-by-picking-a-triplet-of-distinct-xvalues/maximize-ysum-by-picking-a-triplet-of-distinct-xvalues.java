class Solution {
    public class pair{
        int data;
        int idx;
        pair(int data , int idx){
            this.data = data;
            this.idx= idx;

        }
    }
    public int maxSumDistinctTriplet(int[] x, int[] y) {
        // for this we have to creat the heap that are the contains the  value and the index of the ele where the we have to maintain the such as the sorting wehich sort the ele as the baiss ont eh value and the index also we  keep in the pair combines if the ele are the identical then we have to not taking take ele thatn we have to take anotehr ele from the max heap as per the heap we have to for main tian the identical property we have to main the set if the set keep taht vale then we can not take taht value otherr wise wehave to take that value '
        PriorityQueue<pair> pq = new PriorityQueue<>((a,b) -> Integer.compare(b.data,a.data));
        int n = x.length;
        for(int i = 0;i<n;i++){
        pq.offer(new pair(y[i],x[i]));
        }
        var st = new HashSet<>();
        int k = 3;
        int sum = 0;
        while(k>0 && !pq.isEmpty()){
            pair use = pq.poll();
            if(!st.contains(use.idx)){
             sum+=use.data;
             k--;
             st.add(use.idx);
            }
        }
        return k==0?sum:-1;
    }
}