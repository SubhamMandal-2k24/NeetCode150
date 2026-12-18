class Solution {
    public int trap(int[] height) {
        //1. Prefix Array, TimeComplexity=O(n) and SpaceComplexity=O(n).
            // int[] left = new int[height.length];
            // int[] right = new int[height.length];
            // int leftMax = 0;
            // int rightMax = 0;
            // int ans = 0;
            // for(int i=0; i<height.length; i++){
            //     leftMax = Math.max(leftMax,height[i]);
            //     left[i] = leftMax;
            // }
            // for(int i=height.length-1; i>=0; i--){
            //     rightMax = Math.max(rightMax,height[i]);
            //     right[i] = rightMax;
            // }
            // for(int i=0; i<height.length; i++){
            //     ans += (Math.min(right[i],left[i])-height[i]);
            // }
            // return ans;

        //2. Prefix Array, TimeComplexity=O(n) and SpaceComplexity=O(n).
            // int[] left = new int[height.length];
            // int[] right = new int[height.length];
            // left[0] = height[0];
            // right[height.length-1] = height[height.length-1];
            // int ans = 0;
            // for(int i=1; i<height.length; i++){
            //     left[i] = Math.max(left[i-1],height[i]);
            // }
            // for(int i=height.length-2; i>=0; i--){
            //     right[i] = Math.max(right[i+1],height[i]);
            // }
            // for(int i=0; i<height.length; i++){
            //     ans += (Math.min(right[i],left[i])-height[i]);
            // }
            // return ans;

        //3. Two Pointer, TimeComplexity=O(n) and SpaceComplexity=O(1).
            int left = 0;
            int right = height.length-1;
            int leftMax = 0;
            int rightMax = 0;
            int ans = 0;
            while(left<right){
                leftMax = Math.max(leftMax,height[left]);
                rightMax = Math.max(rightMax, height[right]);
                if(leftMax<rightMax){
                    ans += leftMax-height[left];
                    left++;
                }else{
                    ans += rightMax-height[right];
                    right--;
                }
            }
            return ans;
    }
}
