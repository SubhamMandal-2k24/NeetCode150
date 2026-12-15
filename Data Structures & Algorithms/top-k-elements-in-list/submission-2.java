class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        //1. Using HashMap, TimeComplexity=O(nlogn) and SpaceComplexity=O(n).
            // HashMap<Integer, Integer> map = new HashMap<>();
            // for(int num : nums){
            //     map.put(num, map.getOrDefault(num, 0)+1);
            // }

            // List<Map.Entry<Integer, Integer>> list = new ArrayList<>(map.entrySet());
            // list.sort((a, b) -> b.getValue() - a.getValue());

            // int[] ans = new int[k];
            // for(int i=0; i<k; i++){
            //     ans[i] = list.get(i).getKey();
            // } 

            // return ans;

        //2. Using HashMap, TimeComplexity=O(nlogn) and SpaceComplexity=O(n).
            // HashMap<Integer, Integer> map = new HashMap<>();
            // for(int num : nums){
            //     map.put(num, map.getOrDefault(num, 0)+1);
            // }

            // List<Map.Entry<Integer, Integer>> list = new ArrayList<>(map.entrySet());
            // list.sort((a,b) -> Integer.compare(b.getValue(), a.getValue()));

            // int[] ans = new int[k];
            // for(int i=0; i<k; i++){
            //     ans[i] = list.get(i).getKey();
            // } 

            // return ans;

        //3. Using Bucket Sort, TimeComplexity=O(n) and SpaceComplexity=O(n).
            HashMap<Integer, Integer> map = new HashMap<>();
            for(int num : nums){
                map.put(num, map.getOrDefault(num, 0)+1);
            }

            List<Integer>[] buckets = new List[nums.length+1];
            for(Map.Entry<Integer, Integer> val : map.entrySet()){
                int freq = val.getValue();
                if(buckets[freq] == null) buckets[freq] = new ArrayList<>();
                buckets[freq].add(val.getKey());
            }

            List<Integer> list = new ArrayList<>();
            for(int i=buckets.length-1; i>=0 && list.size()<k; i--){
                if(buckets[i] != null){
                    list.addAll(buckets[i]);
                }
            }

            int[] ans = new int[k];
            for(int i=0; i<k; i++){
                ans[i] = list.get(i);
            }
            return ans;
    }
}
