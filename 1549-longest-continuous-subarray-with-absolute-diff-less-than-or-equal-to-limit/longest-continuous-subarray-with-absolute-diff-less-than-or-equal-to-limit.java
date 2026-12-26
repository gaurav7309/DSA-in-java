class Solution {
    public class Pair{
        int data;
        int idx;
        Pair(int data,int idx){
            this.data = data;
            this.idx = idx;
        }
    }
    public int longestSubarray(int[] nums, int limit) {
        int n  = nums.length;
          // we have to perform the comparator for the question onthe we have to sort the ele on the bases of the first ele then idx baise after that we have to each of the time ele are the insert into the heap and also each of the time we jave to check fpr the give and the comign ele is he |pq.peek()-nums[end]|>limit then we have to remove the ele from the heap nad this process should be in the whilce loop and after the peek ele of the heap should be the stating point of the subarray then we jave to the calculate the Math.max(max,end-start+1); thsi is the process of for the solbing of this question
 
        PriorityQueue<Pair> minpq = new PriorityQueue<>((a,b) ->{
        if(a.data==b.data){
            return Integer.compare(b.idx,a.idx);
        }
        return Integer.compare(a.data,b.data);
       
        });

        // thsi is the for max ele we have to each of the tinechecl for the maxlele and the min ele subtraction shold be with in the range of the limit and the also check for the ele   if not then we havr to remove athat  elel formt rhe both the heaps 

        PriorityQueue<Pair> maxpq = new PriorityQueue<>((a,b) ->{
        if(a.data==b.data){
            return Integer.compare(b.idx,a.idx);
        }
        return Integer.compare(b.data,a.data);
       
        });
        int start = 0;
        int max = 0;
        for(int end = 0;end<n;end++){
        minpq.add(new Pair(nums[end],end));
        maxpq.add(new Pair(nums[end],end));
        while(!maxpq.isEmpty() && !minpq.isEmpty() &&  maxpq.peek().data-minpq.peek().data>limit){
           start++;
           while(!minpq.isEmpty() && minpq.peek().idx<start){
            minpq.poll();
           }
           // remove the first that ele whose ele range are the not int  tehn range of the elethat are the going out standing 
             while(!maxpq.isEmpty() && maxpq.peek().idx<start){
            maxpq.poll();
           }
            
        }

       
        
        max = Math.max(max,end-start+1);
        
       
        }
      return max;
        
    }
}