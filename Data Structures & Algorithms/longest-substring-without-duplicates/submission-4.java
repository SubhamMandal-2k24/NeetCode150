class Solution {
    public int lengthOfLongestSubstring(String s) {
        //1. Brute Force, TimeComplexity=O(n^2) and SpaceComplexity=O(n).
            if(s.length()==0) return 0;
            if(s.length()==1) return 1;
            int ans = 1;
            for(int i=0; i<s.length(); i++){
                HashSet<Character> set = new HashSet<>();
                for(int j=i; j<s.length(); j++){
                    if(set.contains(s.charAt(j))){
                        break;
                    }
                    set.add(s.charAt(j));
                    ans = Math.max(ans, set.size());
                }
            }
            return ans;
    }
}
