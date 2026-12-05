class Solution {
    public int countValidStrings(int n, int k) {
        int [] arr = new int [n];
        Arrays.fill(arr,26);
        for(int i = 0;i<n;i++){
        int use = i+k;
        if(use<n){
        arr[use] = 25;
        }

        }
        long ans = 1;
        long mod = (long)1e9+7;
        for(int i = 0;i<n;i++){
        ans = (ans*arr[i])%mod;
        }
        return (int)ans;
    }
}