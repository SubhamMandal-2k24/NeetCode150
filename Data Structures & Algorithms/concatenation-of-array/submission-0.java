class Solution {
    public int[] getConcatenation(int[] nums) {
        //1. Using a Single Loop, TimeComplexity=O(n) and SpaceComplexity=O(1) excluding output.
            int[] arr = new int[2*nums.length];
            for(int i=0; i<nums.length; i++){
                arr[i] = nums[i];
                arr[nums.length+i] = nums[i];
            }
            return arr;
    }
}