class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        int m = matrix.length;
        int n = matrix[0].length;
        for(int i=0;i<m;i++) {
            int lo=0;
            int hi=n-1;
            while(lo<=hi) {
                int mid = lo+(hi-lo)/2;
                if(matrix[i][mid]==target) return true;
                else if(matrix[i][mid]>target) hi=mid-1;
                else lo=mid+1;
            }
        }
        return false;
        
    }
}