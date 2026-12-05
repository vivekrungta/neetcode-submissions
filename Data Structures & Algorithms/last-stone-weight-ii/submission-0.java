class Solution {
    public int lastStoneWeightII(int[] stones) {
        int s=0;
        for(int stone:stones) s+=stone;
        boolean[] dp= new boolean[s/2+1];
        dp[0]=true;
        for(int stone:stones){
            for(int i=s/2;i>=stone;i--){
                dp[i]|= dp[i-stone];
            }
        }
        for(int i=s/2;i>=0;i--){
            if(dp[i]) return s-2*i;
        }
        return 0;

    }
}