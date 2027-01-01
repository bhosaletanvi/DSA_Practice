class Solution {
    boolean binarySearch(int matrix[][],int target,int row,int m){
        int l = 0;
        int r = m-1;

        while(l<=r){
            int mid = l + (r-l)/2;

            if(matrix[row][mid]==target) return true;

            if(matrix[row][mid]<target) l = mid+1;
            else r = mid-1;
        }

        return false;
    }
    public boolean searchMatrix(int[][] matrix, int target) {
        int n = matrix.length;
        int m = matrix[0].length;

        for(int i=0;i<n;i++){
            if(matrix[i][0]<=target && target<=matrix[i][m-1]){
                if(binarySearch(matrix,target,i,m)) return true;
            }
        }

        return false;
    }
}