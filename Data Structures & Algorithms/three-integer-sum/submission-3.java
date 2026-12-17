class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        //1. Using Brute Force, TimeComplexity=O(n^3) and SpaceComplexity=O(n^2) --> TLE.
            // Arrays.sort(nums);
            // HashSet<List<Integer>> result = new HashSet<>();
            // for(int i=0; i<nums.length-2; i++){
            //     for(int j=i+1; j<nums.length-1; j++){
            //         for(int k=j+1; k<nums.length; k++){
            //             if(nums[i]+nums[j]+nums[k]==0){
            //                 result.add(Arrays.asList(nums[i],nums[j],nums[k]));
            //             }
            //         }
            //     }
            // }
            // return new ArrayList<>(result);

        //2. Using Brute Force, TimeComplexity=O(n^3) and SpaceComplexity=O(n^2) --> TLE.
            // HashSet<List<Integer>> result = new HashSet<>();
            // for(int i=0; i<nums.length-2; i++){
            //     for(int j=i+1; j<nums.length-1; j++){
            //         for(int k=j+1; k<nums.length; k++){
            //             if(nums[i]+nums[j]+nums[k]==0){
            //                 List<Integer> triplet = Arrays.asList(nums[i],nums[j],nums[k]);
            //                 Collections.sort(triplet);
            //                 result.add(triplet);
            //             }
            //         }
            //     }
            // }
            // return new ArrayList<>(result);

        //3. Using Hashing, TimeComplexity=O(n^2) and SpaceComplexity=O(n^2).
            // HashSet<List<Integer>> result = new HashSet<>();
            // for(int i=0; i<nums.length-1; i++){
            //     HashSet<Integer> set = new HashSet<>();
            //     for(int j=i+1; j<nums.length; j++){
            //         int third = -(nums[i]+nums[j]);
            //         if(set.contains(third)){
            //             List<Integer> list = Arrays.asList(nums[i],nums[j],third);
            //             Collections.sort(list);
            //             result.add(list);
            //         }
            //         set.add(nums[j]); 
            //     }
            // }
            // return new ArrayList<>(result);

        //4. Using Two Pointers, TimeComplexity=O(n^2) and SpaceComplexity=O(1) excluding output and sorting.
            List<List<Integer>> result = new ArrayList<>();
            Arrays.sort(nums);
            for(int i=0; i<nums.length; i++){
                if(i>0 && nums[i]==nums[i-1]) continue;
                int j = i+1;
                int k = nums.length-1;
                while(j<k){
                    int sum = nums[i]+nums[j]+nums[k];
                    if(sum<0) j++;
                    else if(sum>0) k--;
                    else{
                        result.add(Arrays.asList(nums[i],nums[j],nums[k]));
                        j++;
                        k--;
                        while(j<k && nums[j]==nums[j-1]) j++;
                        while(j<k && nums[k]==nums[k+1]) k--;
                    }
                }
            }
            return result;
    }
}
