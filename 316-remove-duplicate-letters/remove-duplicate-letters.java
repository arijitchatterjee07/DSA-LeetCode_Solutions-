class Solution
{
    public String removeDuplicateLetters(String s)
    {
        int[] lastIndex = new int[26];
        for (int i = 0; i < s.length(); i++)
        {
            lastIndex[s.charAt(i) - 'a'] = i;
        }
        boolean[] seen = new boolean[26];
        char[] stack = new char[s.length()];
        int top = -1;
        for (int i = 0; i < s.length(); i++)
        {
            char c = s.charAt(i);
            int idx = c - 'a';
            if (seen[idx])
            {
                continue;
            }
            while (top >= 0 && stack[top] > c && lastIndex[stack[top] - 'a'] > i)
            {
                seen[stack[top] - 'a'] = false;
                top--;
            }
            top++;
            stack[top] = c;
            seen[idx] = true;
        }
        String result = "";
        for (int i = 0; i <= top; i++)
        {
            result = result + stack[i];
        }
        return result;
    }
}