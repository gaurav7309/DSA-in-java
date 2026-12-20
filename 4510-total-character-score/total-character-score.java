class Solution {
    public int calculateScore(String word, String chars, int[] limits) {
     int n = word.length();
        int m = chars.length();
        int point  = 0;
        for(int i = 0;i<m;i++){
            int occur = limits[i];
            int check = 0;
            for(int j = 0;j<n;j++){
                if(chars.charAt(i)==word.charAt(j)){
                    check++;
                }
            }
            if(check==occur){
              point+=occur;  
            }
            else if(check!=0 && check!=occur){
                point+=Math.min(occur,check);
            }
        }
        return point;
    }
}