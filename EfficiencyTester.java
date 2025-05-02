import java.util.ArrayList;

public class EfficiencyTester {

    public static int runTimes = 3; // Default value, set by user input

    // Functional interface to allow lambda or method reference
    public interface SortingFunction {
        void sort(ArrayList<Integer> list, int first, int last);
    }

    // Measure time for each method
    public static void measure(String label, ArrayList<Integer> list, String orderType, SortingFunction sorter) {
        long totalTime = 0;

        for (int r = 0; r < runTimes; r++) {
            ArrayList<Integer> copy = new ArrayList<>(list);
            long start = System.currentTimeMillis();
            sorter.sort(copy, 0, copy.size() - 1);
            long end = System.currentTimeMillis();
            totalTime += (end - start);
        }

        long average = totalTime / runTimes;
        System.out.printf("%s → Average Time Taken: %d ms over %d runs.%n", label, average, runTimes);

        // Log to CSV using ResultLogger
        ResultLogger.log(
            HybridQuickSorter.hybridMethod,
            HybridQuickSorter.pivotStrategy,
            HybridQuickSorter.cutoff,
            label.split(" ")[0],  
            orderType,
            EfficiencyTester.runTimes,
            average
        );
    }
}
