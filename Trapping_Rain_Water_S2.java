// Time Complexity : O(n)
// Space Complexity : O(1)

class Solution {
    public int trap(int[] height) {
        int max_bar_idx = 0;

        // finding the maximum bar
        for(int i=1; i<height.length; i++) {
            if(height[i] > height[max_bar_idx])
            max_bar_idx = i;
        }

        int total_water = 0;

        int max_left = height[0];
        // calculating total water from left to max_bar_idx
        for(int i=1; i<max_bar_idx; i++) {
            if(max_left > height[i]) {
                total_water += max_left - height[i];
            }

            max_left = max(max_left, height[i]);  // updating max_left
        }

        int max_right = height[height.length-1];
        // calculating total water from right to max_bar_idx
        for(int i=height.length-1; i>max_bar_idx; i--) {
            if(max_right > height[i]) {
                total_water += max_right - height[i];
            }

            max_right = max(max_right, height[i]);  // update the max_right
        }

        return total_water;
    }

    int max(int a, int b) {
        return a > b ? a : b;
    }
}
