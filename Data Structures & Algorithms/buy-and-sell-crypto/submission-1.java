class Solution {
    public int maxProfit(int[] prices) {
        //1. Brute Force, TimeComplexity=O(n^2) and SpaceComplexity=O(1).
            // int ans = 0;
            // for(int i=0; i<prices.length-1; i++){
            //     for(int j=i+1; j<prices.length; j++){
            //         int val = prices[j]-prices[i];
            //         ans = Math.max(ans, val);
            //     }
            // }
            // return ans;

        //2. Sliding Window (Two Pointers), TimeComplexity=O(n) and SpaceComplexity=O(1).
            int left = 0;
            int right = 1;
            int ans = 0;
            while(right<prices.length){
                if(prices[left]<prices[right]){
                    int profit = prices[right]-prices[left];
                    ans = Math.max(ans, profit);
                }else left = right;
                right++;
            }
            return ans;
    }
}
