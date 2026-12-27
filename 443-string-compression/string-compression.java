class Solution
{
    public int compress(char[] chars)
    {
        int sum=0;
        int i=0;
        int n=chars.length;
        while(i<n)
        {
            char cur=chars[i];
            int count=0;
            while(i<n&&chars[i]==cur)
            {
                i++;
                count++;
            }
            chars[sum++]=cur;
            if(count>1)
            {
                String cnt=Integer.toString(count);
                for(int j=0;j<cnt.length();j++)
                {
                    chars[sum++]=cnt.charAt(j);
                }
            }
        }
        return sum;
    }
}