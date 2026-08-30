import java.io.PrintWriter;
import java.util.Locale;
import java.util.Random;

public class ThresholdSweep {
    public static void main(String[] args) {
        int[] sizes = {512, 1024, 2048};
        int[] thresholds = {4, 8, 16, 32, 64, 128, 256, 512};
        int numTrials = 3;

        warmUp();

        try (PrintWriter pw = new PrintWriter("threshold_sweep.csv")) {
            pw.println("Size,BaseCaseSize,Recursive,Strassen");

            for (int n : sizes) {
                int[][] A = generateRandomMatrix(n);
                int[][] B = generateRandomMatrix(n);

                for (int threshold : thresholds) {
                    if (threshold > n) {
                        continue;
                    }

                    SquareMatrixMultiplyRecursive.baseCaseSize = threshold;
                    StrassensMethod.baseCaseSize = threshold;

                    double totalRecursive = 0;
                    double totalStrassen = 0;

                    for (int trial = 0; trial < numTrials; trial++) {
                        long start1 = System.nanoTime();
                        SquareMatrixMultiplyRecursive.multiply(A, B, n);
                        long end1 = System.nanoTime();
                        totalRecursive += (end1 - start1) / 1e6;

                        long start2 = System.nanoTime();
                        StrassensMethod.multiply(A, B, n);
                        long end2 = System.nanoTime();
                        totalStrassen += (end2 - start2) / 1e6;
                    }

                    double avgRecursive = totalRecursive / numTrials;
                    double avgStrassen = totalStrassen / numTrials;

                    pw.printf(Locale.US, "%d,%d,%.3f,%.3f%n", n, threshold, avgRecursive, avgStrassen);
                    System.out.printf(Locale.US,
                            "n=%d, baseCaseSize=%d -> Recursive: %.3f ms, Strassen: %.3f ms%n",
                            n, threshold, avgRecursive, avgStrassen);
                }
            }
        } catch (java.io.FileNotFoundException e) {
            System.err.println("Could not create threshold_sweep.csv: " + e.getMessage());
        }
    }

    private static void warmUp() {
        System.out.println("Warming up JIT...");
        int n = 256;
        SquareMatrixMultiplyRecursive.baseCaseSize = 64;
        StrassensMethod.baseCaseSize = 64;
        for (int i = 0; i < 20; i++) {
            int[][] A = generateRandomMatrix(n);
            int[][] B = generateRandomMatrix(n);
            SquareMatrixMultiply.multiply(A, B, n);
            SquareMatrixMultiplyRecursive.multiply(A, B, n);
            StrassensMethod.multiply(A, B, n);
        }
        System.out.println("Warm-up complete.");
    }

    private static int[][] generateRandomMatrix(int dim) {
        int[][] matrix = new int[dim][dim];
        Random rand = new Random();
        for (int i = 0; i < dim; i++) {
            for (int j = 0; j < dim; j++) {
                matrix[i][j] = rand.nextInt(10);
            }
        }
        return matrix;
    }
}
