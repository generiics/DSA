class Solution {
    public boolean areOccurrencesEqual(String s) {
        HashMap<Character,Integer>map=new HashMap<>();

        for(int i=0;i<s.length();i++){
            char  ch=s.charAt(i);
            map.put(ch,map.getOrDefault(ch,0)+1);

        }
        int count=0;
        for(char ch:map.keySet()){
           if(count==0){
            count=map.get(ch);
           }
            

            if(count!=map.get(ch)){
                return false;
            }
        }
        return true;
    }
}