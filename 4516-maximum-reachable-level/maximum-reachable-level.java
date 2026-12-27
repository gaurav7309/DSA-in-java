class Solution {
    public int maxLevel(int x, int fastRate, int slowRate, int t) {
        int curr = x;
        while(curr<100){
            int cost = (curr<70)?fastRate:slowRate;
            if(t>=cost){
                t -=cost;
                curr++;
            }
            else{
                break;
            }
        }
        return curr;
    }
}