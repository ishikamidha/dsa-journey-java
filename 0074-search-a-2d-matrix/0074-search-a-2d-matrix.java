class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        int rows=matrix.length;
        int column=matrix[0].length;
        int low=0;
        int high=(rows*column)-1;
        while(low<=high){
            int mid=low+(high-low)/2;
            int val = matrix[mid/column][mid%column];

            if(val==target) return true;
            else if(val<target) low=mid+1;
            else high=mid-1;
        }
        return false;
    }
}