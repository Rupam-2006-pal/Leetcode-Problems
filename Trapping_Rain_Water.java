class Trapping_Rain_Water {
    public int trap(int[] height) {
        int[] right_l_b = new int[height.length];  // contain right longest bar
        int[] left_l_b = new int[height.length];  // contain left longest bar

        // right_l_b[height.length-1] = 0;   // already stored 0 as default value
        for(int i=height.length-2; i>=0; i--) {
            right_l_b[i] = height[i+1] > right_l_b[i+1] ? height[i+1] : right_l_b[i+1];
        }

        // left_l_b[0] = 0;  // already stored 0 as default value
        for(int i=1; i<height.length; i++) {
            left_l_b[i] = height[i-1] > left_l_b[i-1] ? height[i-1] : left_l_b[i-1];
        }

        int sum = 0;
        int min_bar;

        for(int i=0; i<height.length; i++) {
            min_bar = min(left_l_b[i], right_l_b[i]);

            if(min_bar > height[i]) {
                sum += min_bar - height[i];
            }
        }

        return sum;

    }
    int min(int a, int b) {
        return a > b ? b : a;
    }
}
