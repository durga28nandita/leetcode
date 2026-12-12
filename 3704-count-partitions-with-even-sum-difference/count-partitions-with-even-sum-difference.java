class Solution {
    public int countPartitions(int[] nums) {
        int t=0;
        for(int i:nums)
        {
            t+=i;
        }
        if(t%2==0)
        {
            return nums.length-1;
        }
        return 0;
    }
}