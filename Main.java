import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.util.Locale;

public class Main {
    public static void main(String[] args) {
        int[] testSizes = {
                32, 48, 60, 96, 128, 160, 192, 224, 256, 288, 300, 320, 384, 448, 512, 576,
                640, 704, 768, 832, 896, 960, 1024, 1152, 1280, 1408, 1536, 1664, 1792, 1920, 2048
        };

        double[] multiplyTimes = new double[testSizes.length];
        double[] recursiveTimes = new double[testSizes.length];
        double[] strassenTimes = new double[testSizes.length];

        int numTrials = 5;

        for (int k = 0; k < testSizes.length; k++) {
            int n = testSizes[k];
            double totalMultiply = 0;
            double totalRecursive = 0;
            double totalStrassen = 0;

            for (int trial = 0; trial < numTrials; trial++) {
                int[][] A = generateRandomMatrix(n);
                int[][] B = generateRandomMatrix(n);
                int[][] C = new int[n][n];

                int newDim = powerOfTwo(n);
                int[][] paddedA = padMatrix(A, newDim);
                int[][] paddedB = padMatrix(B, newDim);
                int[][] paddedC = padMatrix(C, newDim);

                //Square Matrix Multiply
                long start1 = System.nanoTime();
                int[][] C1 = SquareMatrixMultiply.multiply(A, B, n);
                long end1 = System.nanoTime();
                totalMultiply += (end1 - start1) / 1e6;

                //Square Matrix Multiply Recursive
                long start2 = System.nanoTime();
                int[][] C2 = SquareMatrixMultiplyRecursive.multiply(paddedA, paddedB, newDim);
                long end2 = System.nanoTime();
                totalRecursive += (end2 - start2) / 1e6;

                // Strassens Method
                long start3 = System.nanoTime();
                int[][] C3 = StrassensMethod.multiply(paddedA, paddedB, newDim);
                long end3 = System.nanoTime();
                totalStrassen += (end3 - start3) / 1e6;
            }

            multiplyTimes[k] = totalMultiply / numTrials;
            recursiveTimes[k] = totalRecursive / numTrials;
            strassenTimes[k] = totalStrassen / numTrials;

            System.out.printf(
                    "Size %d averaged over %d trials -> Classical: %.3f ms, Recursive: %.3f ms, Strassen: %.3f ms%n",
                    n, numTrials, multiplyTimes[k], recursiveTimes[k], strassenTimes[k]);
        }

        try (

                java.io.PrintWriter pw = new java.io.PrintWriter("timings.csv")) {
            pw.println("Size,Classical,Recursive,Strassen");
            for (int i = 0; i < testSizes.length; i++) {
                pw.printf(Locale.US, "%d,%.3f,%.3f,%.3f%n",
                        testSizes[i], multiplyTimes[i], recursiveTimes[i], strassenTimes[i]);
            }
        } catch (java.io.FileNotFoundException e) {
            System.err.println("Could not create timings.csv: " + e.getMessage());
        }

    }

    private static int[][] generateRandomMatrix(int dim) {
        int[][] matrix = new int[dim][dim];
        java.util.Random rand = new java.util.Random();
        for (int k = 0; k < dim; k++) {
            for (int j = 0; j < dim; j++) {
                matrix[k][j] = rand.nextInt(10);
            } // for j
        } // for k
        return matrix;
    }

    private static int powerOfTwo(int n) {
        int k = 1;
        while (k < n) {
            k *= 2;
        }
        return k;
    }

    private static int[][] padMatrix(int[][] X, int newDim) {
        int oldDim = X.length;
        int[][] padded = new int[newDim][newDim];
        for (int k = 0; k < oldDim; k++) {
            for (int j = 0; j < oldDim; j++) {
                padded[k][j] = X[k][j];
            }
        }
        return padded;
    }
}
