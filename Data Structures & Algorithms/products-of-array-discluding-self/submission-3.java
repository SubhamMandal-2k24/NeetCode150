class Solution {
    public int[] productExceptSelf(int[] nums) {
        //1. Brute Force, TimeComplexity=O(n^2) ans SpaceComplexity=O(1) ---> TLE.
            // int[] arr = new int[nums.length];
            // for(int i=0; i<nums.length; i++){
            //     int prod = 1;
            //     int idx1 = i+1;
            //     int idx2 = i-1;
            //     while(idx1<=nums.length-1){
            //         prod = prod*nums[idx1];
            //         idx1++;
            //     }
            //     while(idx2>=0){
            //         prod = prod*nums[idx2];
            //         idx2--;
            //     }
            //     arr[i] = prod;
            // }
            // return arr;

        //2. Brute Force, TimeComplexity=O(n^2) ans SpaceComplexity=O(1) ---> TLE.
            // int[] arr = new int[nums.length];
            // for(int i=0; i<nums.length; i++){
            //     int prod = 1;
            //     for(int j=0; j<nums.length; j++){
            //         if(i!=j) prod = prod*nums[j];
            //     }
            //     arr[i] = prod;
            // }
            // return arr;

        //3. Prefix-Suffix Product, TimeComplexity=O(n) ans SpaceComplexity=O(n).
            // int[] prefix = new int[nums.length+1];
            // prefix[0] = 1;
            // for(int i=1; i<nums.length; i++){
            //     prefix[i] = prefix[i-1]*nums[i-1];
            // }

            // int[] suffix = new int[nums.length+1];
            // suffix[nums.length-1] = 1;
            // for(int i=nums.length-2; i>=0; i--){
            //     suffix[i] = suffix[i+1]*nums[i+1];
            // }

            // int[] ans = new int[nums.length];
            // for(int i=0; i<nums.length; i++){
            //     ans[i] = prefix[i]*suffix[i];
            // }
            // return ans;

        //4. Prefix-Suffix Product, TimeComplexity=O(n) ans SpaceComplexity=O(1).
            int[] ans = new int[nums.length];
            ans[0] = 1;
            for(int i=1; i<nums.length; i++){
                ans[i] = ans[i-1]*nums[i-1];
            }
            
            int suffix = 1;
            for(int i=nums.length-2; i>=0; i--){
                suffix = suffix*nums[i+1];
                ans[i] *= suffix;
            }
            return ans;
    }
}  
