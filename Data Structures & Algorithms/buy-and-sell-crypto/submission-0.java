class Solution {
    public int maxProfit(int[] prices) {
        //1. Brute Force, TimeComplexity=O(n^2) and SpaceComplexity=O(1).
            int ans = 0;
            for(int i=0; i<prices.length-1; i++){
                for(int j=i+1; j<prices.length; j++){
                    int val = prices[j]-prices[i];
                    ans = Math.max(ans, val);
                }
            }
            return ans;
    }
}
