class Solution {
    public int firstUniqueEven(int[] nums) {
        HashMap<Integer,Integer> map=new HashMap<>();
        for(int i=0;i<nums.length;i++)
        {
            if(nums[i]%2==0)
            {
                map.put(nums[i],map.getOrDefault(nums[i],0)+1);
            }
        }
        for(int j:nums)
        {
            if(j%2==0 && map.get(j)==1)
            {
                return j;
            }
        }
        return -1;
        
    }
}