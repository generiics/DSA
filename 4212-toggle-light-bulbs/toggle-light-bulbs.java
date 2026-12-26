class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        int[] arr=new int[101];
        for(int i=0;i<bulbs.size();i++){
            int j=bulbs.get(i);

            if(arr[j]==0){
                arr[j]=1;
            }else{
                arr[j]=0;
            }
        }
        List<Integer> res=new ArrayList<>();
        for(int i=0;i<=100;i++){
            if(arr[i]==1){
                res.add(i);
            }
        }
    
    return res;
}
}