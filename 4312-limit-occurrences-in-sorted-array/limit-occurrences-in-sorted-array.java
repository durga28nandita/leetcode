class Solution {
    public int[] limitOccurrences(int[] nums, int k) {
        ArrayList<Integer> l=new ArrayList<>();
        HashMap<Integer,Integer> map=new HashMap<>();
        for(int i=0;i<nums.length;i++)
        {
            int f=map.getOrDefault(nums[i],0);
            if(f<k)
            {
                l.add(nums[i]);
                map.put(nums[i],f+1);
            }
        }
        int []ans=new int[l.size()];
        for(int i=0;i<ans.length;i++)
        {
            ans[i]=l.get(i);
        }
        return ans;
    }
}