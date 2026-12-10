class Solution {
    public int[] concatWithReverse(int[] nums) {
        ArrayList<Integer> l=new ArrayList<>();
        for(int i=0;i<nums.length;i++)
        {
            l.add(nums[i]);
        }
        for(int i=nums.length-1;i>=0;i--)
        {
            l.add(nums[i]);
        }
        int[] ans=new int [l.size()];
        for(int j=0;j<l.size();j++)
        {
            ans[j]=l.get(j);
        }
        return ans;        
    }
}