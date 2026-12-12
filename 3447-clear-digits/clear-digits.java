class Solution {
    public String clearDigits(String s) {
        Stack <Character> st=new Stack<>();
        for (int i=0;i<s.length();i++)
        {
            char ch=s.charAt(i);
            if (st.size() == 0 || Character.isLetter(ch))
            {
                st.push(ch);
            }
            else if (Character.isDigit(ch))
            {
                st.pop();
            }
        }
        StringBuilder sb = new StringBuilder();
        while (!st.isEmpty()) 
        {
            sb.append(st.pop());
        }
        return sb.reverse().toString();
    }
}