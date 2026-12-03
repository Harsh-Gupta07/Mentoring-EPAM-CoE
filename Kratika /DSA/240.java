class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        int row=matrix.length-1;
        int col=0;
         boolean t=false;
        while(row>=0 && col<matrix[0].length){
            if(matrix[row][col]==target){
            t=true;
            break;}
            
            if(matrix[row][col]>target)
            row--;
            else if(matrix[row][col]<target)
            col++;
             

        }
       return t; 
        
    }
}
