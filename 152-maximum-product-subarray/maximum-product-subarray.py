class Solution(object):
    def maxProduct(self, nums):
        """
        :type nums: List[int]
        :rtype: int
        """
        maxp=minp=res=nums[0]
        for i in nums[1:]:
            if(i<0):
                maxp,minp=minp,maxp
            maxp=max(i,i*maxp)
            minp=min(i,i*minp)
            res=max(maxp,res)
        return res
        