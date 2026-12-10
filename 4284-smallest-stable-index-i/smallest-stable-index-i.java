class Solution {
    public int firstStableIndex(int[] nums, int k) {
        for(int i=0;i<nums.length;i++)
        {
            int maxl=Integer.MIN_VALUE;
            int minr=Integer.MAX_VALUE;
            for(int l=0;l<=i;l++)
            {
                if(nums[l]>maxl)
                {
                    maxl=nums[l];
                }
            }
            for(int r=i;r<nums.length;r++)
            {
                if(nums[r]<minr)
                {
                    minr=nums[r];
                }
            }
            int s=maxl-minr;
            if(s<=k)
            {
                return i;
            }
        }
        return -1;
        
    }
}