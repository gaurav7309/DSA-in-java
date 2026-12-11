class Solution {
    public int[] deckRevealedIncreasing(int[] deck) {
        var dq  = new ArrayDeque<Integer>();
        Arrays.sort(deck);
        int n = deck.length;
        int [] result = new int[n];
        for(int i = 0;i<n;i++){
        dq.add(i);
        }
        for(int i = 0;i<n;i++){
            int index = dq.pollFirst();
            result[index] = deck[i];
            // repeat all the ele of the queeu untill and the unless the quee become the emepty
            if(!dq.isEmpty()){
            dq.addLast(dq.pollFirst());
            }
        }
        return result;
        
    }
}