class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        int m=matrix.length;
        int n=matrix[0].length;
        // System.out.println(n); //3
        // for(int i=0;i<m;i++){
        //     for(int j=0;j<n;j++){
        //         if(matrix[i][j]==target)
        //         return true;
        //     }

        // }
        // return false;

        // int low=0;
        // int high=m-1;
        // while(low<=high){
        //     int mid=low + (high-low)/2;
        //     if(target<matrix[mid][0]){
        //         high=mid-1;
        //     }else if(target>matrix[mid][n-1]){
        //         low=mid+1;
        //     }else{
        //         int rlow=0, rhigh=n-1;
        //         while(rlow<=rhigh){
        //             int rmid=rlow+(rhigh-rlow)/2;
        //             if(target<matrix[mid][rmid])
        //             rhigh=rmid-1;
        //             else if(target>matrix[mid][rmid])
        //             rlow=rmid+1;
        //             else
        //             return true;
        //         }
        //         return false; // Target wasn't in the only possible row!
        //     }
        // }
        // return false;

        int low=0, high=m*n-1;

        while(low<=high){
            int mid=low+(high-low)/2;
            int val=matrix[mid/n][mid%n];
            if(target>val)
            low=mid+1;
            else if(target<val)
            high=mid-1;
            else
            return true;
        }
        return false;

    }
}
