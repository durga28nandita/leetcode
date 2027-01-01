class Solution {
    public int majorityElement(int[] nums) {
        Arrays.sort(nums);
        int h=nums.length/2;
        return nums[h];
    }
}