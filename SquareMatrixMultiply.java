public class SquareMatrixMultiply {
    public static int[][] multiply(int [][] A, int[][] B, int n){
        int[][] C = new int[n][n];
        for (int i = 0; i<n;i++){
            for (int j = 0; j<n;j++){
                for (int k = 0;k<n;k++){
                    C[i][j] += A[i][k]*B[k][j];
                }//for k
            }//for j
        }//for i
        return C;
    }
}