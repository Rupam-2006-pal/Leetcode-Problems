class Solution {
    public void sortColors(int[] nums) {
        // Dutch National Flag Algorithm
        int low, mid, high;

        low = mid = 0;
        high = nums.length-1;

        while(mid <= high) {
            if(nums[mid] == 0) {
                swap(nums, mid, low);
                low++;
                mid++;
            }
            else(nums[mid] == 1) {
                mid++;
            }
            else{
                swap(nums, high, mid);
                high--;
            }
        }
    }
    void swap(int[] arr, int i, int j) {
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }
}