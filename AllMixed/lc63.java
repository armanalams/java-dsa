class Solution {
    // int ans=0;
    public int uniquePaths(int m, int n) {
    //     if(m==1&&n==1){
    //         return 1;
    //     }

    //     ways(0,0,m,n);
    //     return ans;
    // }
    // public void ways(int i, int j, int m, int n){
    //     if(i==m-1 && j==n-1){
    //         ans++;
    //     }else if(i==m||j==n) return;

    //     ways(i,j+1,m,n);
    //     ways(i+1,j,m,n);
    // }

    int dp[][]=new int [m][n];

    for(int i=0; i<m; i++){
        for(int j=0; j<n; j++){
            if(j==0||i==0){
                dp[i][j]=1;
            }else
            dp[i][j]=dp[i][j-1]+ dp[i-1][j];
        }
      
    }
      return dp[m-1][n-1];
}
}
