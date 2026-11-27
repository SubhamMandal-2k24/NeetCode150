class Solution {
    public boolean hasDuplicate(int[] nums) {
        // 1. Brute Force Approach

            // Arrays.sort(nums);
            // for(int i=1; i<nums.length; i++){
            //     if(nums[i]==nums[i-1]){
            //         return true;
            //     }
            // }
            // return false;


        // 2. First Optimization

            HashMap<Integer, Integer> map = new HashMap<>();
            for(int i=0; i<nums.length; i++){
                map.put(nums[i], map.getOrDefault(nums[i], 0)+1);
                if(map.get(nums[i])==2) return true;
            }
            return false;
    }
}