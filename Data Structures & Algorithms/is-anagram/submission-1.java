class Solution {
    public boolean isAnagram(String s, String t) {

        if (s.length() != t.length()) {
            return false;
        }
        HashMap<Character, Integer> map = new HashMap<>();

        for (int i = 0; i < s.length(); i++) {
           int count1 = map.getOrDefault(s.charAt(i), 0);
          map.put(s.charAt(i), count1 + 1);
        }

        for (int j = 0; j < t.length(); j++) {
            int count2 = map.getOrDefault(t.charAt(j), 0);
            if (count2 == 0) {
            return false;
            }
            map.put(t.charAt(j), count2 -1);
        }

       return true;
                
    }
}
