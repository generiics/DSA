class Solution {
    public int countCharacters(String[] words, String chars) {
        HashMap<Character,Integer> map=new HashMap<>();

        for(char c:chars.toCharArray()){
            map.put(c,map.getOrDefault(c,0)+1);
        }
        int ans=0;

        for(String s:words){
            HashMap<Character,Integer> temp=new HashMap<>(map);
            int count=0;

            for( char ch:s.toCharArray()){
                if(temp.containsKey(ch)  && temp.get(ch)>0){
                    temp.put(ch,temp.get(ch)-1);
                    count++;
                }
                else{
                    break;
                }
            }
            if(count==s.length()){
                ans+=s.length();
            }
        }
        return ans;

    }
}