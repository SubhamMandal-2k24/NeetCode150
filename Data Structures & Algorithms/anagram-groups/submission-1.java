class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        //1. Using HashMap, TimeComplexity=O(n*LlogL) and SpaceComplexity=O(n*L).
            // HashMap<String, List<String>> map = new HashMap<>();
            // for(String s : strs){
            //     char[] ch = s.toCharArray();
            //     Arrays.sort(ch);
            //     String key = new String(ch);

            //     if(!map.containsKey(key)){
            //         map.put(key, new ArrayList<>());
            //     }
            //     map.get(key).add(s);
            // }
            // return new ArrayList<>(map.values());

        //2. Using char frequency array, TimeComplexity=O(m*n) and SpaceComplexity=O(n).
            HashMap<String, List<String>> map = new HashMap<>();
            for(String s : strs){
                int[] count = new int[26];
                for(char ch : s.toCharArray()){
                    count[ch-'a']++;
                }
                String key = Arrays.toString(count);
                map.computeIfAbsent(key, x -> new ArrayList<>()).add(s);
            }
            return new ArrayList<>(map.values());
    }
}
