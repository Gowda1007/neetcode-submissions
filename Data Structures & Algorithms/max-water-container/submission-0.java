class Solution {
    public int maxArea(int[] heights) {
        int left = 0;
        int right = heights.length - 1;
        int width = 0;
        int currHeight = 0;
        int area = 0;
        int maxArea = 0;
        while (left < right) {
            width = right - left;
            currHeight = Math.min(heights[left], heights[right]);
            area = currHeight * width;
            maxArea = Math.max(area, maxArea);

            if (heights[left] < heights[right]) {
                left++;
            } else {
                right--;
            }
        }
        return maxArea;
    }
}
