class Solution {
    public String freqAlphabets(String s) {
        HashMap<Integer,Character> map=new HashMap<>();
        String ans="";

        for(int i=1;i<=26;i++){
            map.put(i,(char)('a'+i-1));

        }
        for(int i=0;i<s.length();){
            if(i+2<s.length() && s.charAt(i+2)=='#'){
                int num=Integer.parseInt(s.substring(i,i+2));
                ans+=map.get(num);
                i+=3;
            }
            else{
                int num=s.charAt(i)-'0';
                ans+=map.get(num);
                i++;
            }
        }
        return ans;
    }
}