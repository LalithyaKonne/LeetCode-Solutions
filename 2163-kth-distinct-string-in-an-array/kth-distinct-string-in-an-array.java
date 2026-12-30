class Solution {
    public String kthDistinct(String[] arr, int k) {
        StringBuilder sb=new StringBuilder();
        HashMap<String,Integer> hm=new HashMap<>();
        for(String x:arr)
        {
            hm.put(x,hm.getOrDefault(x,0)+1);
        }
        String res[]=new String[arr.length];
        int j=0;
        for(int i=0;i<arr.length;i++)
        {
            if(hm.get(arr[i])==1)
            {
                res[j]=arr[i];
                j++;
            }
        }
        if(k<=j)
            sb.append(res[k-1]);
        return sb.toString();
    }
}