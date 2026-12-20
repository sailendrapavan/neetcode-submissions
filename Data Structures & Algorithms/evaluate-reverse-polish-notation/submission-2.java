class Solution {
    Stack<Integer> st = new Stack<Integer>();
    public int evalRPN(String[] tokens) {
        for(String token: tokens) {
            if(token.equals("+")){
                int top = st.pop();
                int bottom = st.pop();
                st.push(top+bottom);
            }else if(token.equals("-")) {
                int top = st.pop();
                int bottom = st.pop();
                st.push(bottom-top);
            }else if(token.equals("*")) {
                int top = st.pop();
                int bottom = st.pop();
                st.push(bottom*top);
            }else if(token.equals("/")) {
                int top = st.pop();
                int bottom = st.pop();
                st.push(bottom/top);
            }else {
                st.push(Integer.valueOf(token));
            }
        }
        return st.pop();
    }
}
