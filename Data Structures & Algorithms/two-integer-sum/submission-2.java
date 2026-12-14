class Solution {
    public int[] twoSum(int[] nums, int target) {
        //1. Brute Force, TimeComplexity=O(n^2) and SpaceComplexity=O(1).
            // for(int i=0; i<nums.length-1; i++){
            //     for(int j=i+1; j<nums.length; j++){
            //         if(nums[i]+nums[j]==target) return new int[]{i,j};
            //     }
            // }
            // return new int[] {-1, -1};


        //2. Using HashMap, TimeComplexity=O(n) and SpaceComplexity=O(n).
            HashMap<Integer, Integer> map = new HashMap<>();
            for(int i=0; i<nums.length; i++){
                int req = target - nums[i];
                if(map.containsKey(req)) return new int[] {map.get(req), i};
                map.put(nums[i], i);
            }
            return new int[] {-1, -1};
    }
}
