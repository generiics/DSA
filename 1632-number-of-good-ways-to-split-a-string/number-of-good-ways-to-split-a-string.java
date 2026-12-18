class Solution {
    public int numSplits(String s) {
        HashMap<Character,Integer> map1=new HashMap<>();
        HashMap<Character,Integer> map2=new HashMap<>();

        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            map1.put(ch,map1.getOrDefault(ch,0)+1);
        }
        int count=0;
        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            map2.put(ch,map2.getOrDefault(ch,0)+1);
            map1.put(ch,map1.get(ch)-1);

            if(map1.get(ch)==0){
                map1.remove(ch);
            }
            if(map1.size()==map2.size()){
                count++;
            }
        }
        return count;
    }
}