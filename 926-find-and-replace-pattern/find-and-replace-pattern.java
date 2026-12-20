class Solution {
    public List<String> findAndReplacePattern(String[] words, String pattern) {
        List<String> ans = new ArrayList<>();
        for (int i = 0; i < words.length; i++) {
            String word = words[i];
            HashMap<Character, Character> map1 = new HashMap<>();
            HashMap<Character, Character> map2 = new HashMap<>();
            boolean match = true;
            for (int j = 0; j < word.length(); j++) {
                char ch1 = word.charAt(j);
                char ch2 = pattern.charAt(j);
                if (map1.containsKey(ch1)) {
                    if (map1.get(ch1) != ch2) {
                        match = false;
                        break;
                    }
                } else {
                    map1.put(ch1, ch2);
                }
                if (map2.containsKey(ch2)) {
                    if (map2.get(ch2) != ch1) {
                        match = false;
                        break;
                    }
                } else {
                    map2.put(ch2, ch1);
                }
            }
            if (match) {
                ans.add(word);
            }
        }
        return ans;
    }
}