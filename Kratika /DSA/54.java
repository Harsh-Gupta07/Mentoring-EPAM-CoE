class Solution {
    public List<Integer> spiralOrder(int[][] matrix) {
        List<Integer> result=new ArrayList<>();
        int m=matrix.length-1;
        int n=matrix[0].length-1;
        int startrow=0;
        int startcol=0;

        while(startrow<=m && startcol<=n){
            for(int j=startcol;j<=n;j++ )
            {
                 result.add(matrix[startrow][j]);
            
            }
            for(int i=startrow+1;i<=m;i++)
            {
                result.add(matrix[i][n]);
            
            }
            if(startrow<m){
             for(int j=n-1;j>=startcol;j--)
            {
                result.add(matrix[m][j]);
            
            }
            }
            if(startcol<n){
             for(int i=m-1;i>=startrow+1;i--)
            {
                result.add(matrix[i][startcol]);
            
            }
            }
            startrow++;
            startcol++;
            m--;
            n--;
        }
        return result;
    }
}
