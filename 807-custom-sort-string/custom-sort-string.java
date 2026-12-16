class Solution {
    public String customSortString(String order, String s) {
        HashMap<Character,Integer> map= new HashMap<>();
        String ans="";
        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            map.put(ch,map.getOrDefault(ch,0)+1);
        }
        for(int i=0;i<order.length();i++){
            char ch=order.charAt(i);

            if(map.containsKey(ch)){
                int freq=map.get(ch);
                for(int j=0;j<freq;j++){
                    ans+=ch;
                }
                map.remove(ch);
            }
        }
        for(char ch:map.keySet()){
            int freq=map.get(ch);
            for(int i=0;i<freq;i++){
                ans+=ch;
            }
            
        }
        return ans;
    }
}