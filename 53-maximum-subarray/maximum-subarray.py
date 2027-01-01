class Solution(object):
    def maxSubArray(self, nums):
        """
        :type nums: List[int]
        :rtype: int
        """
        curr=nums[0]
        m=nums[0]
        for i in nums[1:]:
            curr=max(i,curr+i)
            m=max(curr,m)
        return m
        