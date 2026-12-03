class Solution {
    public int maxArea(int[] height) {
        int left = 0, right = height.length - 1;
        int best = 0;
        while (left < right) {
            // water is limited by the shorter wall
            int h = Math.min(height[left], height[right]);
            best = Math.max(best, h * (right - left));
            // the shorter wall is the bottleneck: move it
            if (height[left] < height[right]) left++;
            else right--;
        }
        return best;
    }
}
