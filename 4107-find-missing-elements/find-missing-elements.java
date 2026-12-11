class Solution {
    public List<Integer> findMissingElements(int[] nums) {
        Arrays.sort(nums);
        List<Integer> ans=new ArrayList<>();
        int i=0;
        for(int val=nums[0];val<=nums[nums.length-1];val++)
        {
            if(i<nums.length && nums[i]==val)
            {
                i++;
            }
            else
            {
                ans.add(val);
            }
        }
        return ans;
        
        
    }
}