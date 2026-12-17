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

        //3. Using Two Pointers, TimeComplexity=O(n^2) and SpaceComplexity=O(1).
            HashSet<List<Integer>> result = new HashSet<>();
            for(int i=0; i<nums.length-1; i++){
                HashSet<Integer> set = new HashSet<>();
                for(int j=i+1; j<nums.length; j++){
                    int third = -(nums[i]+nums[j]);
                    if(set.contains(third)){
                        List<Integer> list = Arrays.asList(nums[i],nums[j],third);
                        Collections.sort(list);
                        result.add(list);
                    }
                    set.add(nums[j]); 
                }
            }
            return new ArrayList<>(result);
            


    }
}
