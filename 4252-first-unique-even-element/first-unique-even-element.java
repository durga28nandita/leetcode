class Solution {
    public int firstUniqueEven(int[] nums) {
        int []f=new int[101];
        for(int i:nums)
        {
            if(i%2==0)
            {
                f[i]++;
            }
        }
        for(int j:nums)
        {
            if(j%2==0 && f[j]==1)
            {
                return j;
            }
        }
        return -1;
        
    }
}