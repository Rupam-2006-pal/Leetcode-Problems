// Just 1 traversal
// Time Complexity - O(n)
// Space Complexity - O(1)

class Solution {
    public int trap(int[] height) {
        int left, right, max_left, max_right, total_water;

        total_water = 0;

        left = 0;
        right = height.length-1;

        max_left = height[0];  // default set lefter most element
        max_right = height[height.length-1];  // default set righter most element

        while(left < right)
        {
            if(height[left] < height[right]) {
                // greedily consider that height[right] is the max for now

                if(height[left] < max_left)
                total_water += max_left - height[left];

                max_left = max(height[left], max_left);

                left++;
            }
            else {
                // greedily consider that height[left] is the max for now

                if(height[right] < max_right)
                total_water += max_right - height[right];

                max_right = max(height[right], max_right);

                right--;
            }
        }

        return total_water;
    }

    int max(int a, int b) {
        return a > b ? a : b;
    }
}