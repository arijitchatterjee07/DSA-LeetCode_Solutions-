class Solution{
    public boolean uniqueOccurrences(int[] arr){
        HashMap<Integer,Integer> hm=new HashMap<>();
        for(int x:arr)
        {
            if(hm.containsKey(x))
            {
                hm.put(x,hm.get(x)+1);
            }
            else
            {
                hm.put(x,1);
            }
        }
        HashSet<Integer> seen=new HashSet<>();
        for(int count:hm.values())
        {
            if(!seen.add(count))
            {
                return false;
            }
        }
        return true;
    }
}