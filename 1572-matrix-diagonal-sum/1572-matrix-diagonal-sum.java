class Solution {
    public int diagonalSum(int[][] mat) {
        int sum = 0;
        int n = mat.length;
        int m = n;
        // for(int i =0;i<n;i++){
        //     for(int j =0;j<n;j++){
        //         if(i==j || i+j==m-1){
        //             sum+= mat[i][j];
        //         }
        //     }
        // }
        // return sum;

        for (int i = 0; i < n; i++) {
            sum+= mat[i][i];
            if (i != n - 1 - i) {
                sum += mat[i][n - 1 - i];
            }

        }
        return sum;
    }
}