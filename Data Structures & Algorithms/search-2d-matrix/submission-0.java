class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        int n=matrix.length;
        System.out.println(n);
        for(int i=0;i<n;i++){
            for(int j=0;j<matrix[0].length;j++){
                if(matrix[i][j]==target)
                return true;
            }

        }
        return false;
    }
}
