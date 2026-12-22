class Solution {
    public int minDeletion(String s, int k) {
    HashMap<Character,Integer> hm=new HashMap<>();
    for(char ch:s.toCharArray())
    {
        hm.put(ch,hm.getOrDefault(ch,0)+1);
    }
    int distinct=hm.size();
    if(distinct<=k)
        return 0;
    ArrayList<Integer> al=new ArrayList<>(hm.values());
    Collections.sort(al);
    int count=0;
    for(int i=0;i<distinct-k;i++)
    {
        count+=al.get(i);
    }
    return count;
    }
}