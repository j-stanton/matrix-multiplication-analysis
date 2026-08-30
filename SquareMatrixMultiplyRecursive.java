public class SquareMatrixMultiplyRecursive {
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

        int[][] C = new int[paddedN][paddedN];
        int subDim = paddedN/2;

        int [][] A11 = new int[subDim][subDim];
        int [][] A12 = new int[subDim][subDim];
        int [][] A21 = new int[subDim][subDim];
        int [][] A22 = new int[subDim][subDim];
        int [][] B11 = new int[subDim][subDim];
        int [][] B12 = new int[subDim][subDim];
        int [][] B21 = new int[subDim][subDim];
        int [][] B22 = new int[subDim][subDim];
        int [][] C11 = new int[subDim][subDim];
        int [][] C12 = new int[subDim][subDim];
        int [][] C21 = new int[subDim][subDim];
        int [][] C22 = new int[subDim][subDim];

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

        addInto(C11, multiply(A11, B11, subDim));
        addInto(C11, multiply(A12, B21, subDim));

        addInto(C12, multiply(A11, B12, subDim));
        addInto(C12, multiply(A12, B22, subDim));

        addInto(C21, multiply(A21, B11, subDim));
        addInto(C21, multiply(A22, B21, subDim));

        addInto(C22, multiply(A21, B12, subDim));
        addInto(C22, multiply(A22, B22, subDim));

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
    private static void addInto(int[][] target, int[][] source) {
        for (int i = 0; i < target.length; i++) {
            for (int j = 0; j < target.length; j++) {
                target[i][j] += source[i][j];
            }
        }
    }

}