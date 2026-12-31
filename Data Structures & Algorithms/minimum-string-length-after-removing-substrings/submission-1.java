class Solution {
    public int minLength(String s) {
        Stack<Character> st=new Stack<>();
        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            if(st.isEmpty()){
                st.push(ch);
                continue;
            }
            int top=st.peek()-'A';
            if((top == 0 && ch == 'B') || (top == 2 && ch == 'D')){
                st.pop();
            }else{
                st.push(ch);
            }
        }
        return st.size();
    }
}
