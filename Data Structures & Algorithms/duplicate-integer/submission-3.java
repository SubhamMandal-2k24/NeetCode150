class Solution {
    public boolean hasDuplicate(int[] nums) {
        //1. Using Brute Force, TimeComplexity=O(nlogn) and SpaceComplexity=O(1).
            // Arrays.sort(nums);
            // for(int i=1; i<nums.length; i++){
            //     if(nums[i]==nums[i-1]){
            //         return true;
            //     }
            // }
            // return false;

        //2. Using HashMap, TimeComplexity=O(n) and SpaceComplexity=O(n).
            // HashMap<Integer, Integer> map = new HashMap<>();
            // for(int i=0; i<nums.length; i++){
            //     map.put(nums[i], map.getOrDefault(nums[i], 0)+1);
            //     if(map.get(nums[i])==2) return true;
            // }
            // return false;

        //3. Using HashSet, TimeComplexity=O(n) and SpaceComplexity=O(n).
            HashSet<Integer> set = new HashSet<>();
            for(int num : nums){
                set.add(num);
            } 
            if(nums.length==set.size()) return false;
            else return true;
    }
}