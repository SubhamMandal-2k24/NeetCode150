class Solution {
    public int longestConsecutive(int[] nums) {
        HashSet<Integer> set = new HashSet<>();
        int ans = 0;
        for(int num : nums){
            int count = 1;
            set.add(num);
            int val = num;
            while(set.contains(val-1)){
                count++;
                val--;
            }
            while(set.contains(num+1)){
                count++;
                num++;
            }
            ans = Math.max(ans, count);
        }
        return ans;
    }
}
