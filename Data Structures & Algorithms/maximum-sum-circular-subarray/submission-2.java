class Solution {
    public int maxSubarraySumCircular(int[] nums) {
        int minSum = nums[0];
        int maxSum = nums[0];
        int currMin = nums[0];
        int currMax = nums[0];
        int totalSum = nums[0];
        for(int i=1;i<nums.length;i++){
            currMin=Math.min(nums[i],nums[i]+currMin);
            currMax=Math.max(nums[i],nums[i]+currMax);
            maxSum = Math.max(maxSum,currMax);
            minSum = Math.min(minSum,currMin);
            totalSum+=nums[i];
        }
        return totalSum==minSum?maxSum:Math.max(maxSum,totalSum-minSum);
    }
}