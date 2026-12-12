class Solution(object):
    def reverseDegree(self, s):
        """
        :type s: str
        :rtype: int
        """
        sum=0
        j=1
        for i in s:
            sum+=(ord('z')-ord(i)+1)*(j)
            j=j+1
        return sum

            