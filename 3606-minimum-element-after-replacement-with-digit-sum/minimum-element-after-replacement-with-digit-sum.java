class Solution {
    public int minElement(int[] nums) {
        int m=Integer.MAX_VALUE;
        for(int i=0;i<nums.length;i++)
        {
            int s=0;
            int n=nums[i];
            while(n!=0)
            {
                s+=n%10;
                n/=10;
            }
            if(s<m)
            {
                m=s;
            }
        }
        return m;
        
    }
}