class Solution {
    public String reverseParentheses(String s) {
        int n = s.length();
        Stack<Character> st =new Stack<>();
        StringBuilder ans = new StringBuilder();
        for(int i  = 0;i<n;i++){
        if(s.charAt(i)=='('){
            st.push(s.charAt(i));
        }
        else if(s.charAt(i)>='a' && s.charAt(i)<='z'){
            st.push(s.charAt(i));
        }
        // else if(s.charAt(i)==')' && i==n-1){
        //         while(!st.isEmpty()){
        //             if(st.peek()!='('){
        //         ans+=st.peek();
        //         }
        //         st.pop();
        //         }
        //         break;
        //       }
        else if(s.charAt(i)==')'){
          var st1= new ArrayList<Character>();
            while(st.peek()!='('){
          
            st1.add(st.pop());

            }
            st.pop(); // removeing  the (  parthesis
              // after removing all the with the parenthises keeping again fomr the st1 to the st
              for(int j = 0;j<st1.size();j++){
                st.push(st1.get(j));

              }
        }
              

        }

        for(char ch: st){
            if(ch!='(')
          ans.append(ch);
                
            }
        
        
        return ans.toString();
    }
}