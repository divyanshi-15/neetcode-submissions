class Solution {
    public int trap(int[] height) {
        int length = height.length;
        int[] prefixMax  = new int[length];
        prefixMax[0] = height[0];
        for(int i = 1; i <= length - 1; i ++) {
            prefixMax[i] = Math.max(prefixMax[i-1], height[i]);
        }
        int[] suffixMax = new int[length];
        suffixMax[length-1] = height[length - 1];
        for(int i = length - 2; i >= 0; i --){
            suffixMax[i] = Math.max(suffixMax[i + 1], height[i]);
        }
        int total = 0;
        for(int i = 0; i < length; i ++){
            int leftMax = prefixMax[i];
            int rightMax = suffixMax[i];
            total += Math.min(leftMax, rightMax) - height[i];
        }
        return total;
    }
}
