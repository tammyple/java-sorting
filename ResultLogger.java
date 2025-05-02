import java.io.*;
import java.util.HashMap;
import java.util.Map;

public class ResultLogger {
    // Map to track which files have already written their headers
    private static final Map<String, Boolean> headerWritten = new HashMap<>();

    public static void logDynamic(String callerClass, String hybridMethod, String pivotStrategy, int cutoff,
                                String day, String orderType, int runTimes, long avgTime) {

        String fileName;

        // Determine which file to write to based on the caller class
        if (callerClass.contains("QuickSortTest")) {
            fileName = "quicksort_results.csv";
        } else if (callerClass.contains("HybridQuickSorter") || callerClass.contains("HybridMostlySorted")) {
            fileName = "hybrid_results.csv";
        } else {
            fileName = "general_results.csv"; // fallback for other test classes
        }

        try {
            File file = new File(fileName);
            boolean isNewFile = file.createNewFile(); // Creates file if it doesn't exist

            // Create writer in append mode
            PrintWriter writer = new PrintWriter(new FileWriter(fileName, true));

            // Write header if this file hasn’t written a header yet
            if (!headerWritten.getOrDefault(fileName, false)) {
                writer.println("HybridMethod,PivotStrategy,Cutoff,Day,OrderType,RunTimes,AverageTime(ms)");
                headerWritten.put(fileName, true);
            }

            // Write result row
            writer.printf("%s,%s,%d,%s,%s,%d,%d%n",
                    hybridMethod, pivotStrategy, cutoff, day, orderType, runTimes, avgTime);

            writer.close();
        } catch (IOException e) {
            System.out.println("Error writing to CSV: " + e.getMessage());
        }
    }
}