import java.util.Scanner;

import sorting.BubbleSort;
import sorting.MergeSort;
import sorting.QuickSort;
import searching.LinearSearch;
import searching.BinarySearch;
import patterns.SlidingWindow;
import patterns.TwoPointer;
import graphs.Graph;
import graphs.BFS;
import graphs.DFS;

/**
 * Algorithm Demonstrator — Java console side.
 * Prints a step-by-step trace of each algorithm so you can follow
 * exactly what it's doing internally. Pair this with web/index.html
 * for the visual equivalent of the same algorithms.
 */
public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            printMenu();
            choice = readInt(sc);
            System.out.println();

            switch (choice) {
                case 1 -> run("Bubble Sort", () -> BubbleSort.sort(sampleArray()));
                case 2 -> run("Merge Sort", () -> MergeSort.sort(sampleArray()));
                case 3 -> run("Quick Sort", () -> QuickSort.sort(sampleArray()));
                case 4 -> run("Linear Search", () -> LinearSearch.search(sampleArray(), 23));
                case 5 -> run("Binary Search", () -> BinarySearch.search(sortedSampleArray(), 23));
                case 6 -> run("Sliding Window (max sum, k=3)", () -> SlidingWindow.maxSubarraySum(sampleArray(), 3));
                case 7 -> run("Two Pointer (pair sum = 30)", () -> TwoPointer.findPairWithSum(sortedSampleArray(), 30));
                case 8 -> run("Graph BFS", Main::runBFS);
                case 9 -> run("Graph DFS", Main::runDFS);
                case 0 -> System.out.println("Goodbye!");
                default -> System.out.println("Not a valid option, try again.");
            }
            System.out.println();
        } while (choice != 0);

        sc.close();
    }

    private static void printMenu() {
        System.out.println("=== Algorithm Demonstrator ===");
        System.out.println(" Sorting:    1) Bubble  2) Merge  3) Quick");
        System.out.println(" Searching:  4) Linear  5) Binary");
        System.out.println(" Patterns:   6) Sliding Window  7) Two Pointer");
        System.out.println(" Graphs:     8) BFS  9) DFS");
        System.out.println(" 0) Exit");
        System.out.print("Choose: ");
    }

    private static int readInt(Scanner sc) {
        while (!sc.hasNextInt()) {
            sc.next();
            System.out.print("Enter a number: ");
        }
        return sc.nextInt();
    }

    private static void run(String label, Runnable action) {
        System.out.println("--- " + label + " ---");
        action.run();
    }

    private static int[] sampleArray() {
        return new int[]{17, 5, 23, 9, 41, 12, 8};
    }

    private static int[] sortedSampleArray() {
        return new int[]{5, 8, 9, 12, 17, 23, 41};
    }

    private static void runBFS() {
        Graph g = sampleGraph();
        BFS.traverse(g, 0);
    }

    private static void runDFS() {
        Graph g = sampleGraph();
        DFS.traverse(g, 0);
    }

    // 0-5 vertices forming a small connected graph
    private static Graph sampleGraph() {
        Graph g = new Graph(6);
        g.addEdge(0, 1);
        g.addEdge(0, 2);
        g.addEdge(1, 3);
        g.addEdge(2, 4);
        g.addEdge(3, 5);
        g.addEdge(4, 5);
        return g;
    }
}
