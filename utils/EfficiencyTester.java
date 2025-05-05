package utils;

import algorithms.QuickSort;
import algorithms.HybridQuickSorter;
import algorithms.HybridMostlySorted;

import java.util.ArrayList;

public class EfficiencyTester {
    public static int runTimes = 3; // Default value; user can override

    // Functional interface
    public interface SortingFunction {
        void sort(ArrayList<Integer> list, int first, int last);
    }

    // Main measure method
    public static void measure(String callerClass, String label, ArrayList<Integer> list, String orderType, SortingFunction sorter) {
        long totalTime = 0;
        boolean failedDueToStack = false;       // StackOverFlow error
        boolean abortedDueToSlowness = false;  // Takes to long to run, inefficient test

        for (int r = 0; r < runTimes; r++) {

            ArrayList<Integer> copy = new ArrayList<>(list);
            try {
                long start = System.currentTimeMillis();
                sorter.sort(copy, 0, copy.size() - 1);
                long end = System.currentTimeMillis();
                
                long timeTaken = end - start;
                
                // Abort this configuration if a single run exceeds 7000ms
                if (timeTaken > 7000) {
                    System.out.printf("%s → ABORTED: Run %d took too long (%d ms), likely inefficient.%n", label, r + 1, timeTaken);
                    abortedDueToSlowness = true;
                    break;
                }
                
                totalTime += timeTaken;
            } catch (StackOverflowError e) {
                System.out.printf("Stack overflow during run %d for %s%n", r + 1, label);
                failedDueToStack = true;
                break;
            } catch (Exception e) {
                System.out.printf("Error during run %d for %s: %s%n", r + 1, label, e.getMessage());
                failedDueToStack = true;
                break;
            }
        }

        long average = (failedDueToStack || abortedDueToSlowness ) ? -1 : totalTime / runTimes;
        
        // Stop run if encounter error/stackoverflow/inefficiency
        if (average == -1) {
            if (abortedDueToSlowness) {
                System.out.printf("%s → ABORTED due to slow performance%n", label);
            } else {
                System.out.printf("%s → FAILED due to StackOverflow or error%n", label);
            }
        } else {
            System.out.printf("%s → Average Time Taken: %d ms over %d runs.%n", label, average, runTimes);
        }

        // Determine hybridMode, hybridMethod, cutoff based on CallerClass (algorithm method)
        String hybridMode = switch (callerClass) {
            case "HybridQuickSorter" -> "SmallEnough";
            case "HybridMostlySorted" -> "MostlySorted";
            case "AdaptiveHybrid" -> "Custom";
            default -> "quick";
        };
        
        String hybridMethod = switch (callerClass) {
            case "HybridQuickSorter" -> HybridQuickSorter.hybridMethod;
            case "HybridMostlySorted" -> HybridMostlySorted.hybridMethod;
            case "AdaptiveHybrid" -> "custom-adaptive";
            default -> "quick";
        };
        
        String pivotStrategy = switch (callerClass) {
            case "QuickSortTest" -> QuickSort.pivotStrategy;
            case "HybridQuickSorter" -> HybridQuickSorter.pivotStrategy;
            case "HybridMostlySorted" -> HybridMostlySorted.pivotStrategy;
            case "AdaptiveHybrid" -> SortConfig.pivotStrategy; 
            default -> "unknown";
        };

        int cutoff = callerClass.equals("QuickSortTest") || callerClass.equals("AdaptiveHybrid") ? 0 : SortConfig.cutoff;

        // Log results 
        analysis.ResultLogger.logDynamic(
            callerClass,
            hybridMode,
            hybridMethod,
            pivotStrategy,
            cutoff,
            label.split(" ")[0],
            orderType,
            runTimes,
            average
        );
    }
}

