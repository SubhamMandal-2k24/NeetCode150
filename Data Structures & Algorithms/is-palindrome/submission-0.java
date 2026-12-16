class Solution {
    public boolean isPalindrome(String s) {
        //1. Using replaceAll & toLowerCase, TimeComplexity=O(n) and SpaceComplexity=O(n).
            s = s.replaceAll("[^a-zA-Z0-9]", "");
            s = s.toLowerCase();
            for(int i=0; i<s.length()/2; i++){
                if(s.charAt(i) != s.charAt(s.length()-1-i)) return false;
            }
            return true;
    }
}
