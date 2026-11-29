class Solution {
    public int maxArea(int[] heights) {
        int left = 0, right = heights.length - 1, area = 0;
        while(left < right){
            int width = right - left;
            int height = Math.min(heights[left], heights[right]);
            int currArea = width * height;
            if (heights[left] < heights[right]) {
                left++;
            } else {
                right--;
            }
            area = Math.max(area, currArea);
        }
        return area;
    }
}
