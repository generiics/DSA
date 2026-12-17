class Solution {
    public int uniqueMorseRepresentations(String[] words) {
        String[] morse = {
            ".-", "-...", "-.-.", "-..", ".", "..-.",
            "--.", "....", "..", ".---", "-.-", ".-..",
            "--", "-.", "---", ".--.", "--.-", ".-.",
            "...", "-", "..-", "...-", ".--", "-..-",
            "-.--", "--.."
        };

        HashSet<String> set = new HashSet<>();
        for (String s : words) {

            String ans = "";
            for (int i = 0; i < s.length(); i++) {

                char ch = s.charAt(i);
                ans += morse[ch - 'a'];
            }

            set.add(ans);
        }
        return set.size();
    }
}