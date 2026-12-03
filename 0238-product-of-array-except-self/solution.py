class Solution:
    def productExceptSelf(self, nums):
        n = len(nums)
        ans = [1] * n
        # pass 1: ans[i] = product of everything left of i
        left = 1
        for i in range(n):
            ans[i] = left
            left *= nums[i]
        # pass 2: multiply in the product of everything right of i
        right = 1
        for i in range(n - 1, -1, -1):
            ans[i] *= right
            right *= nums[i]
        return ans
