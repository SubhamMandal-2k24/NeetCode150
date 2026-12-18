class Solution {
    public int maxArea(int[] heights) {
        //1. Brute Force, TimeComplexity=O(n^2) and SpaceComplexity=O(1).
            // int ans = 0;
            // for(int i=0; i<heights.length; i++){
            //     for(int j=i+1; j<heights.length; j++){
            //         int width = j-i;
            //         int height = Math.min(heights[j],heights[i]);
            //         int area = width*height;
            //         ans = Math.max(ans, area);
            //     }
            // }
            // return ans;

        //2. Two Pointers, TimeComplexity=O(n) and SpaceComplexity=O(1).
            int ans = 0;
            int left = 0;
            int right = heights.length-1;
            int result = 0;
            while(left<right){
                int width = right-left;
                int height = Math.min(heights[left],heights[right]);
                int area = width*height;
                ans = Math.max(ans, area);
                result = (heights[left]<heights[right]) ? left++ : right--;
            }
            return ans;
    }
}
