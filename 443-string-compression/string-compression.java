class Solution
{
    public int compress(char[] chars)
    {
        Queue<Character> queue=new ArrayDeque<>();
        int i=0;
        int n=chars.length;
        while (i < n)
        {
            char cur=chars[i];
            int count=0;
            while(i<n && chars[i] == cur)
            {
                i++;
                count++;
            }
            queue.add(cur);
            if(count>1)
            {
                String cnt=Integer.toString(count);
                for(int j=0;j<cnt.length();j++)
                {
                    queue.add(cnt.charAt(j));
                }
            }
        }
        int sum=0;
        while(!queue.isEmpty())
        {
            chars[sum++]=queue.remove();
        }
        return sum;
    }
}