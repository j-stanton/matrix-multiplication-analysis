import os
import pandas as pd
import matplotlib.pyplot as plt
import numpy as np

# Load CSV
df = pd.read_csv("timings.csv", thousands=',')
print(df)

OUTPUT_DIR = "graphs"
os.makedirs(OUTPUT_DIR, exist_ok=True)

x = df['Size']
y_cols = ['Classical', 'Recursive', 'Strassen']

# --------------------------
# Original plot
# --------------------------
for col in y_cols:
    plt.plot(x, df[col], marker='o', label=col)

plt.xlabel("Matrix Size")
plt.ylabel("Time (ms)")
plt.title("Matrix Multiplication Timing")
plt.legend()
plt.grid(True)
plt.xticks(rotation=45)
plt.tight_layout()
plt.savefig(os.path.join(OUTPUT_DIR, "timing.png"))
plt.show()

# --------------------------
# Log-log plot
# --------------------------
plt.figure()
for col in y_cols:
    plt.plot(np.log10(x), np.log10(df[col]), marker='o', label=col)

plt.xlabel("log10(Matrix Size)")
plt.ylabel("log10(Time ms)")
plt.title("Log-Log Plot of Matrix Multiplication Timing")
plt.legend()
plt.grid(True)
plt.tight_layout()
plt.savefig(os.path.join(OUTPUT_DIR, "log_log.png"))
plt.show()

# --------------------------
# Zoom on smaller sizes
# --------------------------
plt.figure()
small_indices = x <= 256  # adjust cutoff as needed
for col in y_cols:
    plt.plot(x[small_indices], df[col][small_indices], marker='o', label=col)

plt.xlabel("Matrix Size (small)")
plt.ylabel("Time (ms)")
plt.title("Matrix Multiplication Timing (Small Sizes)")
plt.legend()
plt.grid(True)
plt.tight_layout()
plt.savefig(os.path.join(OUTPUT_DIR, "small_sizes.png"))
plt.show()

# --------------------------
# Zoom on larger sizes
# --------------------------
plt.figure()
large_indices = x >= 512  # adjust cutoff as needed
for col in y_cols:
    plt.plot(x[large_indices], df[col][large_indices], marker='o', label=col)

plt.xlabel("Matrix Size (large)")
plt.ylabel("Time (ms)")
plt.title("Matrix Multiplication Timing (Large Sizes)")
plt.legend()
plt.grid(True)
plt.tight_layout()
plt.savefig(os.path.join(OUTPUT_DIR, "large_sizes.png"))
plt.show()
