class Solution {
    public String reverseWords(String s) {
        String[] ch=s.trim().split("\\s+");
        for (int i=0,j=ch.length-1;i<j;i++,j--)
        {
            String temp=ch[i];
            ch[i]=ch[j];
            ch[j]=temp;
        }
        return String.join(" ",ch);
    }
}