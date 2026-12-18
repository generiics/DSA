class Solution {
    public boolean closeStrings(String word1, String word2) {
        if(word1.length() !=word2.length()){
            return false;
        }
        HashMap<Character,Integer> map1=new HashMap<>();
        HashMap<Character,Integer> map2=new HashMap<>();
        
        for(int i=0;i<word1.length();i++){
            char c=word1.charAt(i);
            map1.put(c,map1.getOrDefault(c,0)+1);
        }
        for(int i=0;i<word2.length();i++){
            char ch=word2.charAt(i);
            map2.put(ch,map2.getOrDefault(ch,0)+1);
        }

        if(!map1.keySet().equals(map2.keySet())){
            return false;
        }

        ArrayList<Integer> list1=new ArrayList<>(map1.values());
        ArrayList<Integer> list2=new ArrayList<>(map2.values());

        Collections.sort(list1);
        Collections.sort(list2);

        return list1.equals(list2);
    }
}