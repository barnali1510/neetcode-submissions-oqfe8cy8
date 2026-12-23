class Solution {
    public int maxArea(int[] heights) {

        int left = 0;
        int right = heights.length-1;

        int maxWater = 0;

        while(left < right) {
            int height = Math.min(heights[left], heights[right]);
            int weidth = right - left;
            int area = height * weidth;
            maxWater = Math.max(area, maxWater);

            if(heights[left] < heights[right]) {
                left++;
            } else {
                right--;
            }
        }

        return maxWater;
        
    }
}
