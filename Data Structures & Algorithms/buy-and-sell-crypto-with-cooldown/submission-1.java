class Solution {
    public int maxProfit(int[] prices) {
        return helper(prices,0,1,new Integer[prices.length][2]);
    }
    public int helper(int[] prices,int i,int buying,Integer[][] state){
        if(i>=prices.length) return 0;
        if(state[i][buying]!=null) return state[i][buying];
        int cooldown = helper(prices,i+1,buying,state);
        if(buying==1){
            int buy = helper(prices,i+1,0,state)-prices[i];
            state[i][buying] =Math.max(buy,cooldown);
        } else {
            int sell = helper(prices,i+2,1,state)+prices[i];
            state[i][buying] =Math.max(sell,cooldown);
        }
        return state[i][buying];
    }
}
