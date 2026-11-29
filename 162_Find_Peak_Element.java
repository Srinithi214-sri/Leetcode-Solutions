class Solution {
    public int findPeakElement(int[] nums) {
         int maxVal = nums[0];
        int maxIndex = 0;
        
        if (nums.length == 1) {
            return 0;
        }
        
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] > maxVal) {
                maxVal = nums[i];
                maxIndex = i;
            }
        }
        return maxIndex;
    }
}
