class Solution {
    public int minimizedStringLength(String s) {
        HashMap<Character,Integer> x = new HashMap<>();
        int n=s.length();
        for (int i=0;i<n;i++) 
        {
            x.put(s.charAt(i),1);
        }
        return x.size();
    }
}