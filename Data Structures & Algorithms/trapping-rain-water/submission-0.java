class Solution {
    public int trap(int[] height) {
        //1. Brute Force, TimeComplexity=O() and SpaceComplexity=O().
            int[] left = new int[height.length];
            int[] right = new int[height.length];
            int leftMax = 0;
            int rightMax = 0;
            int ans = 0;
            for(int i=0; i<height.length; i++){
                leftMax = Math.max(leftMax,height[i]);
                left[i] = leftMax;
            }
            for(int i=height.length-1; i>=0; i--){
                rightMax = Math.max(rightMax,height[i]);
                right[i] = rightMax;
            }
            for(int i=0; i<height.length; i++){
                ans += (Math.min(right[i],left[i])-height[i]);
            }
            return ans;
            
        
    }
}
