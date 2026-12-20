class Solution {
    public int equalPairs(int[][] grid) {
        int m =grid.length;
        int n=grid[0].length;
        int trans[][]=new int[m][n] ;
        for(int i=0; i<m; i++){
            for(int j=0; j<n; j++){
                trans[j][i]=grid[i][j];
            }
        }
        
        int count=0;
        for(int i=0; i<m; i++){
            for(int j=0; j<n; j++){
                if(Arrays.equals(grid[i], trans[j])){
                    count++;
                }
            }
        }
        return count;
    }
}
