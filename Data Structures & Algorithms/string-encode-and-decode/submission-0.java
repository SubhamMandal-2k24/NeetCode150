class Solution {
    //1. Using length prefix with delimiter, TimeComplexity=O(m) and SpaceComplexity=O(m).
        public String encode(List<String> strs) {
            StringBuilder encodedString = new StringBuilder();
            for(String str : strs){
                encodedString.append(str.length()).append("#").append(str);
            }
            return encodedString.toString();
        }

        public List<String> decode(String str) {
            List<String> result = new ArrayList<>();
            int i = 0;
            while(i<str.length()){
                int j=i;
                while(str.charAt(j) != '#'){
                    j++;
                }
                int length = Integer.parseInt(str.substring(i,j));
                result.add(str.substring(j+1, j+1+length));
                i = j+1+length;
            }
            return result;
        }
}
