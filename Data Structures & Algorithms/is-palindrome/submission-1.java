class Solution {
    public boolean isPalindrome(String s) {
        //1. Using replaceAll & toLowerCase, TimeComplexity=O(n) and SpaceComplexity=O(n).
            // s = s.replaceAll("[^a-zA-Z0-9]", "");
            // s = s.toLowerCase();
            // for(int i=0; i<s.length()/2; i++){
            //     if(s.charAt(i) != s.charAt(s.length()-1-i)) return false;
            // }
            // return true;

        //2. Using two pointers, TimeComplexity=O(n) and SpaceComplexity=O(1).
            int left = 0;
            int right = s.length()-1;
            while(left<right){
                if(!Character.isLetterOrDigit(s.charAt(left))){
                    left++;
                    continue;
                }
                if(!Character.isLetterOrDigit(s.charAt(right))){
                    right--;
                    continue;
                }
                if(Character.toLowerCase(s.charAt(left)) != Character.toLowerCase(s.charAt(right))){
                    return false;
                }
                left++;
                right--;
            }
            return true;
    }
}
