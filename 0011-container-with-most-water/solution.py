class Solution:
    def maxArea(self, height):
        left, right = 0, len(height) - 1
        best = 0
        while left < right:
            # water is limited by the shorter wall
            h = min(height[left], height[right])
            best = max(best, h * (right - left))
            # the shorter wall is the bottleneck: move it
            if height[left] < height[right]:
                left += 1
            else:
                right -= 1
        return best
