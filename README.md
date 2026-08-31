# Matrix Multiplication Analysis

Benchmarks three square matrix multiplication algorithms in Java and plots the timing results with Python.

## Algorithms

- **Classical** (`SquareMatrixMultiply.java`) — standard O(n³) triple-loop multiply.
- **Recursive** (`SquareMatrixMultiplyRecursive.java`) — divide-and-conquer block multiply, falls back to classical for n ≤ `baseCaseSize` (public static field, default `128`).
- **Strassen** (`StrassensMethod.java`) — Strassen's algorithm, same `baseCaseSize` fallback (default `128`).

Both classes expose `baseCaseSize` so the crossover into classical multiply can be tuned per algorithm instead of being hardcoded. The default of `128` was found empirically with `ThresholdSweep.java` (see below). `n <= 1` is the floor if you override it and going lower isn't valid, since the padding logic would recurse forever on a 1×1 matrix.

## Running the benchmark

```bash
javac *.java
java Main
```

`Main.java`:
- Runs a JIT warm-up phase before timing starts.
- Times each algorithm over a range of matrix sizes (powers of two and odd sizes, from 32 up to 3072), averaged over 5 trials per size.
- Verifies all three algorithms produce identical results each trial and aborts if they disagree.
- Writes results to `timings.csv` (`Size,Classical,Recursive,Strassen`, times in ms).

## Plotting results

Set up a virtual environment once:

```bash
python3 -m venv venv
source venv/bin/activate
pip install -r requirements.txt
```

Then run:

```bash
source venv/bin/activate  # if not already active
python3 graph.py
```

Reads `timings.csv` and produces:
- A linear timing plot across all sizes.
- A log-log plot.
- Zoomed views for small (≤256) and large (≥512) matrix sizes.

## Finding a good base-case threshold

`ThresholdSweep.java` fixes matrix size `n` at a few representative large values (512, 1024, 2048) and sweeps `baseCaseSize` (4, 8, 16, ..., 512) for each, timing Recursive and Strassen at every combination. The threshold that minimizes time for a given `n` is the crossover point, where one more level of splitting stops being worth it and it's cheaper to just run classical multiply directly.

```bash
javac *.java
java ThresholdSweep
```

Writes `threshold_sweep.csv` (`Size,BaseCaseSize,Recursive,Strassen`). Plot it with:

```bash
python3 plot_threshold_sweep.py
```

Produces `graphs/threshold_sweep_recursive.png` and `graphs/threshold_sweep_strassen.png` — one line per `n`, x-axis is the threshold (log scale). The minimum of each curve is the threshold to hardcode (or leave tunable) for that algorithm.

Note: this is a separate, slower sweep than `Main.java`'s benchmark — it's testing overhead per recursion level, not end-to-end timing across sizes.
