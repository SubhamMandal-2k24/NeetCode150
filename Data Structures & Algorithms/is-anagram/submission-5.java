class Solution {
    public boolean isAnagram(String s, String t) {
        //1. Using HashMap, TimeComplexity=O(n) and SpaceComplexity=O(n).
            // if(s.length() != t.length()) return false;

            // HashMap<Character, Integer> map1 = new HashMap<>();
            // HashMap<Character, Integer> map2 = new HashMap<>();

            // for(int i=0; i<s.length(); i++){
            //     map1.put(s.charAt(i), map1.getOrDefault(s.charAt(i), 0)+1);
            //     map2.put(t.charAt(i), map2.getOrDefault(t.charAt(i), 0)+1);
            // }

            // for(int i=0; i<s.length(); i++){
            //     if(!map1.get(s.charAt(i)).equals(map2.get(s.charAt(i)))) return false;
            // }

            // return true;

        //2. Using Character ArrayList, TimeComplexity=O(nlogn) and SpaceComplexity=O(n).
            // if(s.length() != t.length()) return false;
            // List<Character> list1 = new ArrayList<>();
            // List<Character> list2 = new ArrayList<>();

            // for(int i=0; i<s.length(); i++){
            //     list1.add(s.charAt(i));
            //     list2.add(t.charAt(i));
            // }

            // Collections.sort(list1);
            // Collections.sort(list2);

            // for(int i=0; i<s.length(); i++){
            //     if(!list1.get(i).equals(list2.get(i))) return false;
            // }

            // return true;

        //3. Using Character Array, TimeComplexity=O(nlogn) and SpaceComplexity=O(n).
            // if(s.length() != t.length()) return false;
            // char[] arr1 = s.toCharArray();
            // char[] arr2 = t.toCharArray();

            // Arrays.sort(arr1);
            // Arrays.sort(arr2);

            // return Arrays.equals(arr1, arr2);

        //4. Using int[26] frequency array, TimeComplexity=O(n) and SpaceComplexity=O(1).
            if(s.length() != t.length()) return false;
            int[] freq = new int[26];

            for(int i=0; i<s.length(); i++){
                freq[s.charAt(i)-'a']++;
                freq[t.charAt(i)-'a']--;
            }

            for(int num : freq){
                if(num != 0) return false;
            }
            return true;
    }
}
