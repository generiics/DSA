class Solution {
    public int countInvertedPyramids(int[][] org) {
        int row=org.length;
        int col=org[0].length;
        int[][] copy=new int[row][];
        for(int i=0;i<row;i++){
            copy[i]=org[i].clone();
        }
        int result=0;
        for(int i=1;i<row;i++){
            for(int j=1;j<col-1;j++){
                if(copy[i][j]==1 && copy[i-1][j]>=1){
                    copy[i][j]=Math.min(copy[i-1][j-1],copy[i-1][j+1])+1;
                    result+=copy[i][j]-1;
                }
            }
        }
        return result;
    }

        public int countPyramids(int[][] grid){
            int result=countInvertedPyramids(grid);
            int row=grid.length;
            int[][] reversed=new int[row][];
            for(int i=0;i<row;i++){
                reversed[i]=grid[row-i-1];
            }
            result+=countInvertedPyramids(reversed);


        
        return result;
    }
}
