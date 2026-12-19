class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        int n = matrix.length;
        int m = matrix[0].length;
        int top = 0;
        int left = 0;
        int bottom = n-1;
        int right = m -1;
        int row =0;
        while(top <= bottom){
            row = top + (bottom - top) / 2;
            if(target == matrix[row][0] || target == matrix[row][m-1]){
                return true;
            }
            else if(target > matrix[row][m-1]){
               top = row+1;
            }else if(target < matrix[row][0]){
                bottom = row -1;
            }else{
                break;
            }
            
        }
        if(top > bottom){
            return false;
        }
        while(left<=right){
                int col = left + (right - left) /2;

                if(matrix[row][col] == target){
                    return true;
                }else if(target < matrix[row][col]){
                    right = col -1;
                }else{
                    left = col +1;
                }
            }
        return false;
    }
}
