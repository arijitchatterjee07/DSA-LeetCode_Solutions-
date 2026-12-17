class Solution
{
    public int longestArithmetic(int[] nums)
    {
        int n=nums.length;
        if(n<=2)
        {
            return n;
        }

        int m=n-1;
        double[] diff=new double[m];
        for(int i=0;i<m;i++)
        {
            diff[i]=nums[i+1]-nums[i];
        }

        int[] left=new int[m];
        int[] right=new int[m];
        for(int i=0;i<m;i++)
        {
            left[i]=1;
            right[i]=1;
        }

        for(int i=1;i<m;i++)
        {
            if(diff[i]==diff[i-1])
            {
                left[i]=left[i-1]+1;
            }
        }

        for(int i=m-2;i>=0;i--)
        {
            if(diff[i]==diff[i+1])
            {
                right[i]=right[i+1]+1;
            }
        }

        int bestDiffs=1;
        for(int i=0;i<m;i++)
        {
            if(left[i]+1>bestDiffs)
            {
                bestDiffs=left[i]+1;
            }
        }

        for(int i=0;i+1<m;i++)
        {
            double target=(diff[i]+diff[i+1])/2.0;
            int count=2;

            if(i-1>=0&&diff[i-1]==target)
            {
                count=count+left[i-1];
            }
            if(i+2<m&&diff[i+2]==target)
            {
                count=count+right[i+2];
            }

            if(count>bestDiffs)
            {
                bestDiffs=count;
            }
        }

        int ans=bestDiffs+1;
        if(ans>n)
        {
            return n;
        }
        return ans;
    }
}