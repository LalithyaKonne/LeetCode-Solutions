class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        List<Integer> al=new ArrayList<>();
        for(int x:bulbs)
        {
            if(al.contains(x))
            {
                al.remove(Integer.valueOf(x));
            }
            else
            {
                al.add(x);
            }
        }
        Collections.sort(al);
        return al;
    }
}