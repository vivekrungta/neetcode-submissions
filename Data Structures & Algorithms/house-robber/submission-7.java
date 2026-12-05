class Solution {
    public int rob(int[] nums) {
        // int dp[] = new int[nums.length+1];
        // dp[0]=0;
        // dp[1]=nums[0];
        // for(int i=2;i<=nums.length;i++){
        //     dp[i]=Math.max(dp[i-1],dp[i-2]+nums[i-1]);
        // }
        return helper(nums,0,nums.length-1);
    }
    public int helper(int[] nums,int l,int h){
        int len = h-l+1;
        int dp[]= new int[len+1];
        dp[0]=0;
        dp[1]=nums[l];
        for(int i=2;i<=len;i++){
           dp[i+l]= Math.max(dp[i-1+l],dp[i-2+l]+nums[i-1+l]);
        }
        return dp[len+l];
    }
}
