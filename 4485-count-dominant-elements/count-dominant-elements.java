class Solution {
    public int countDominantElements(int[] nums) {
        int n=nums.length;
        if(n==1)
            return 1;
        int count=0;
        for(int i=0;i<n;i++)
        {
            int neighbourSum=0;
            int neighnourCount=0;
            if(i>0)
            {
                neighbourSum+=nums[i-1];
                neighnourCount++;
            }
            if(i+1<n)
            {
                neighbourSum+=nums[i+1];
                neighnourCount++;
            }
            if(neighnourCount==0 || (long)nums[i]*neighnourCount>=neighbourSum)
            {
                count++;
            }
        }
        return count;
    }
}