public class StrassensMethod {
    public static int baseCaseSize = 128;

    public static int[][] multiply(int [][] A, int[][] B, int n){
        if (n <= baseCaseSize){
            return SquareMatrixMultiply.multiply(A, B, n);
        }

        int paddedN = n + (n % 2);
        if (paddedN != n){
            A = padMatrix(A, paddedN);
            B = padMatrix(B, paddedN);
        }

        int subDim = paddedN/2;

        int [][] A11 = new int[subDim][subDim];
        int [][] A12 = new int[subDim][subDim];
        int [][] A21 = new int[subDim][subDim];
        int [][] A22 = new int[subDim][subDim];
        int [][] B11 = new int[subDim][subDim];
        int [][] B12 = new int[subDim][subDim];
        int [][] B21 = new int[subDim][subDim];
        int [][] B22 = new int[subDim][subDim];

        for (int i = 0; i<subDim; i++){
            for (int k = 0; k<subDim; k++){
                A11[i][k] = A[i][k];
                A12[i][k] = A[i][k+subDim];
                A21[i][k] = A[i+subDim][k];
                A22[i][k] = A[i+subDim][k+subDim];

                B11[i][k] = B[i][k];
                B12[i][k] = B[i][k+subDim];
                B21[i][k] = B[i+subDim][k];
                B22[i][k] = B[i+subDim][k+subDim];
            }//k
        }//i

        int[][] M1 = multiply(matrixAdd(A11, A22, subDim),matrixAdd(B11, B22, subDim), subDim);
        int[][] M2 = multiply(matrixAdd(A21, A22, subDim),B11, subDim);
        int[][] M3 = multiply(A11,matrixSubtract(B12, B22, subDim), subDim);
        int[][] M4 = multiply(A22,matrixSubtract(B21, B11, subDim), subDim);
        int[][] M5 = multiply(matrixAdd(A11, A12, subDim), B22, subDim);
        int[][] M6 = multiply(matrixSubtract(A21, A11, subDim), matrixAdd(B11, B12, subDim), subDim);
        int[][] M7 = multiply(matrixSubtract(A12, A22, subDim), matrixAdd(B21, B22, subDim), subDim);

        
        int [][] C11 = matrixAdd(matrixSubtract(matrixAdd(M1, M4, subDim), M5, subDim), M7, subDim);
        int [][] C12 = matrixAdd(M3, M5, subDim);
        int [][] C21 = matrixAdd(M2, M4, subDim);
        int [][] C22 = matrixAdd(matrixSubtract(matrixAdd(M1, M3, subDim), M2, subDim), M6, subDim);

        int[][] C = new int[paddedN][paddedN];
        join(C11, C,0,0);
        join(C12,C,0,subDim);
        join(C21,C,subDim,0);
        join(C22,C,subDim,subDim);

        return paddedN == n ? C : cropMatrix(C, n);
    }

    private static int[][] padMatrix(int[][] X, int newDim){
        int oldDim = X.length;
        int[][] padded = new int[newDim][newDim];
        for (int i = 0; i<oldDim; i++){
            System.arraycopy(X[i], 0, padded[i], 0, oldDim);
        }
        return padded;
    }

    private static int[][] cropMatrix(int[][] X, int newDim){
        int[][] cropped = new int[newDim][newDim];
        for (int i = 0; i<newDim; i++){
            System.arraycopy(X[i], 0, cropped[i], 0, newDim);
        }
        return cropped;
    }

    private static void join(int[][] matrixFrom, int[][] matrixTo, int x,int y){
        for (int i = 0; i<matrixFrom.length; i++){
            for (int k = 0; k<matrixFrom.length; k++){
                matrixTo[x+i][y+k] = matrixFrom[i][k];
            }//k
        }//i
    }

    private static int[][] matrixAdd(int[][] A, int[][] B,int n){
        int[][] C = new int[n][n];
        for (int k=0;k<n;k++){
            for (int j=0;j<n;j++){
                C[k][j] = A[k][j] + B[k][j];
            }
        }//for k
        return C;
    }

    private static int[][] matrixSubtract(int[][] A, int[][] B,int n){
        int[][] C = new int[n][n];
        for (int k=0;k<n;k++){
            for (int j=0;j<n;j++){
                C[k][j] = A[k][j] - B[k][j];
            }
        }//for k
        return C;
    }
}
