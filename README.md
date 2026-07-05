# Algorithm Demonstrator

A two-part project for learning and showing off core algorithms and DSA patterns.

## Covered algorithms

| Category  | Algorithms                          |
|-----------|--------------------------------------|
| Sorting   | Bubble Sort, Merge Sort, Quick Sort |
| Searching | Linear Search, Binary Search        |
| Patterns  | Sliding Window, Two Pointer         |
| Graphs    | BFS, DFS                            |

## Running the Java console version

```bash
cd java/src
javac -d ../out Main.java sorting/*.java searching/*.java patterns/*.java graphs/*.java
java -cp ../out Main
```

Then pick an option from the menu (1–9) to see that algorithm's trace printed to
the console — the same underlying logic as the web visualizer, in Java form.

## Project layout

```
algorithm-demonstrator/
├── web/
│   └── index.html          # self-contained visualizer (HTML/CSS/JS)
└── java/
    └── src/
        ├── Main.java        # console menu
        ├── sorting/         # BubbleSort, MergeSort, QuickSort
        ├── searching/       # LinearSearch, BinarySearch
        ├── patterns/        # SlidingWindow, TwoPointer
        └── graphs/          # Graph, BFS, DFS
```