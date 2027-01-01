// LC : 53. Maximum Subarray
class maximumSubArray {
    public int maxSubArray(int[] nums) {
        int maxSum = nums[0];
        int currSum = 0;
        for(int i = 0; i < nums.length; i++){
            currSum = currSum + nums[i];
            maxSum = Math.max(maxSum, currSum);

            if (currSum < 0) {
                currSum = 0;
            }
        }
        return maxSum;
    }
}
