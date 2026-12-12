class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        int row=0;
        int column=matrix[0].length-1;
        boolean found = false;
        while(row<matrix.length && column>=0){
            if(matrix[row][column]==target){
                found=true;
                break;
            }
            else if(matrix[row][column]<target){
                row++;
            }
            else{
                column--;
            }
        }
        return found;
    }
}