import os
import pandas as pd
import matplotlib.pyplot as plt

df = pd.read_csv("threshold_sweep.csv", thousands=',')
print(df)

OUTPUT_DIR = "graphs"
os.makedirs(OUTPUT_DIR, exist_ok=True)

y_cols = ['Recursive', 'Strassen']

for col in y_cols:
    plt.figure()
    for size, group in df.groupby('Size'):
        plt.plot(group['BaseCaseSize'], group[col], marker='o', label=f"n={size}")

    plt.xscale('log', base=2)
    plt.xlabel("Base Case Size (threshold)")
    plt.ylabel("Time (ms)")
    plt.title(f"{col}: Time vs Base Case Size")
    plt.legend()
    plt.grid(True)
    plt.tight_layout()
    plt.savefig(os.path.join(OUTPUT_DIR, f"threshold_sweep_{col.lower()}.png"))
    plt.show()
