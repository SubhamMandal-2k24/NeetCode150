class Solution {
    public int longestConsecutive(int[] nums) {
        //1. Using HashSet, Worst Case TimeComplexity=O(n^2) and SpaceComplexity=O(n). 
            // HashSet<Integer> set = new HashSet<>();
            // int ans = 0;
            // for(int num : nums){
            //     int count = 1;
            //     set.add(num);
            //     int val = num;
            //     while(set.contains(val-1)){
            //         count++;
            //         val--;
            //     }
            //     while(set.contains(num+1)){
            //         count++;
            //         num++;
            //     }
            //     ans = Math.max(ans, count);
            // }
            // return ans;

        //2. Using HashSet with Optimisation, Worst Case TimeComplexity=O(n) and SpaceComplexity=O(n).
            HashSet<Integer> set = new HashSet<>();
            int ans = 0;
            for(int num : nums){
                set.add(num);
            }
            for(int num : nums){
                int count = 1;
                if(!set.contains(num-1)){
                    while(set.contains(num+1)){
                        count++;
                        num++;
                    }
                }
                ans = Math.max(ans, count);
            }
            return ans;
    }
}
