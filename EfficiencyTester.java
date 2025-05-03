import java.util.ArrayList;

public class EfficiencyTester {
    public static int runTimes = 3; // Default value; can be changed by user input

    // Functional interface for general sorting method reference
    public interface SortingFunction {
        void sort(ArrayList<Integer> list, int first, int last);
    }

    // Measure efficiency of sorting algorithm
    public static void measure(String label, ArrayList<Integer> list, String orderType, SortingFunction sorter) {
        long totalTime = 0;
        boolean failedDueToStack = false;

        for (int r = 0; r < runTimes; r++) {
            ArrayList<Integer> copy = new ArrayList<>(list);
            try {
                long start = System.currentTimeMillis();
                sorter.sort(copy, 0, copy.size() - 1);
                long end = System.currentTimeMillis();
                totalTime += (end - start);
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

        long average = failedDueToStack ? -1 : totalTime / runTimes;

        if (average == -1) {
            System.out.printf("%s → FAILED due to StackOverflow or error%n", label);
        } else {
            System.out.printf("%s → Average Time Taken: %d ms over %d runs.%n", label, average, runTimes);
        }

        // Determine the caller class dynamically
        String callerClass = detectCallerClass();

        String hybridMode = switch (callerClass) {
            case "HybridQuickSorter" -> "SmallEnough";
            case "HybridMostlySorted" -> "MostlySorted";
            default -> "quick";
        };

        String hybridMethod = switch (callerClass) {
            case "HybridQuickSorter" -> HybridQuickSorter.hybridMethod;
            case "HybridMostlySorted" -> HybridMostlySorted.hybridMethod;
            default -> "quick";
        };

        String pivotStrategy = switch (callerClass) {
            case "QuickSortTest" -> QuickSort.pivotStrategy;
            case "HybridQuickSorter" -> HybridQuickSorter.pivotStrategy;
            case "HybridMostlySorted" -> HybridMostlySorted.pivotStrategy;
            default -> "unknown";
        };

        int cutoff = callerClass.equals("QuickSortTest") ? 0 : SortConfig.cutoff;

        ResultLogger.logDynamic(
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

    private static String detectCallerClass() {
        StackTraceElement[] stack = Thread.currentThread().getStackTrace();
        for (StackTraceElement element : stack) {
            String className = element.getClassName();
            if (!className.equals(EfficiencyTester.class.getName()) &&
                !className.equals(Thread.class.getName())) {
                return className.substring(className.lastIndexOf('.') + 1);
            }
        }
        return "unknown";
    }
}
