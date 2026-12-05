class Solution {
    public String decryptMessage(String s) {
       int n = s.length();
        Stack<Character> st = new Stack<>();
        StringBuilder str = new StringBuilder();
        
        int i = 0;
        while(i<n){
            if(s.charAt(i)=='#'){
             // if(i+1<n && s.charAt(i+1)>='1' && s.charAt(i+1)<='9'){
                 StringBuilder integer = new StringBuilder();
                 i++;
                 // for the takig the al the integer  that aere teh part of the numver 
                 
                 while(i<n && s.charAt(i)>='0' && s.charAt(i)<='9'){
                     integer = integer.append(s.charAt(i));
                     i++;
                 }
                
                 
                 int temp = Integer.parseInt(integer.toString())%26;
                 StringBuilder kne = new StringBuilder();
                 
                 while(!st.isEmpty()){
                    int use =  (st.pop()-'a');
                     int memp = (use-temp+26)%26;
                     // str = str.append((char)use);
                     kne = kne.append((char)('a'+memp));
                 }
                 str.append(kne.reverse());
             }
             
                else if(s.charAt(i)==' '){
                    str.append(' ');
                    i++;
                }
                else{
                    st.push(s.charAt(i));
                    i++;
                }
            }
            
            // st.push(s.charAt(i));
            // i++;
        //}
        return str.toString();
    }
}