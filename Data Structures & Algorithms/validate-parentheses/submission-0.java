class Solution {
    public boolean isValid(String s) {
        Stack<Character> st=new Stack<>();
        for(int i=0;i<s.length();i++)
        {
            char ch=s.charAt(i);
            if(ch=='('|| ch=='{' || ch=='[')
            st.push(ch);
            char top=st.isEmpty()?'#':st.peek();
            if(ch==')' && top!='('
            || ch=='}' && top!='{'
            || ch==']' && top!='[')
            return false;

            else if(ch==')' && top=='('
            || ch=='}' && top=='{'
            || ch==']' && top=='[')
            st.pop();
        }
        return st.isEmpty();
    }
}
