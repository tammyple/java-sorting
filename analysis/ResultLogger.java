package analysis;

import java.io.*;
import java.util.HashMap;
import java.util.Map;

public class ResultLogger {
    // Track which files have already written their headers
    private static final Map<String, Boolean> headerWritten = new HashMap<>();

    public static void logDynamic(String callerClass, String hybridMode, String hybridMethod, String pivotStrategy, int cutoff,
                                String day, String orderType, int runTimes, long avgTime) {

        String fileName;

        //Determine output file and hybridMode label
        if (callerClass.contains("QuickSortTest")) {
            fileName = "data/quicksort_results.csv";
        } else if (callerClass.contains("HybridMostlySorted") ||
                callerClass.contains("HybridQuickSorter") ||
                callerClass.contains("AdaptiveHybrid")) {
            fileName = "data/hybrid_results.csv";
        } else {
            fileName = "data/general_results.csv";
        }

        try {
            File file = new File(fileName);
            boolean isNewFile = file.createNewFile(); // Create if not exists

            // Open writer in append mode
            PrintWriter writer = new PrintWriter(new FileWriter(fileName, true));

            // Write header if not written yet
            if (!headerWritten.getOrDefault(fileName, false)) {
                writer.println("HybridMode,HybridMethod,PivotStrategy,Cutoff,Day,OrderType,RunTimes,AverageTime(ms)");
                headerWritten.put(fileName, true);
            }

            // Write result line
            writer.printf("%s,%s,%s,%d,%s,%s,%d,%d%n",
                    hybridMode, hybridMethod, pivotStrategy, cutoff,
                    day, orderType, runTimes, avgTime);

            writer.close();
        } catch (IOException e) {
            System.err.println("Error writing to " + fileName + ": " + e.getMessage());
        }
    }
}