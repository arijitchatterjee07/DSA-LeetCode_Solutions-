class Solution {
    public String removeDuplicates(String s) {
        Stack <Character> st=new Stack<>();
        for (int i=s.length()-1;i>=0;i--)
        {
            if (st.size() == 0 || st.peek() != s.charAt(i))
            {
                st.push(s.charAt(i));
            }
            else
            {
                st.pop();
            }
        }
        String str="";
        while (st.size() != 0)
        {
            str+=st.peek();
            st.pop();
        }
        return str;
    }
}