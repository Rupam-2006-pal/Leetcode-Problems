class Solution {
    public void sortColors(int[] nums) {
        int[] count = new int[3];
        
        for(int i=0; i<nums.length; i++) {
            count[nums[i]]++;
        }

        int idx = 0;
        while(count[0] != 0) {
            nums[idx++] = 0;
            count[0]--;
        }
        while(count[1] != 0) {
            nums[idx++] = 1;
            count[1]--;
        }
        while(count[2] != 0) {
            nums[idx++] = 2;
            count[2]--;
        }
    }
}