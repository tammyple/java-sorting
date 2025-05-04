// Refactor sorting configuration for Hybrid sorting algorithms (HybridQuickSorter and HybridMostlySorted)
// Including getting different user inputs for cutoff (value or %), pivotStrategy and runTimes

public class SortConfig {
    public static int cutoff;
    public static int percentageValue;
    public static boolean isPercentage;
    public static String pivotStrategy;
    public static int runTimes;

    // Prompt for common hybrid sorting configuration
    public static void promptCommonInputs(String callerClass) {
        //  1. Prompt user for cutoff value (number or percentage)
        if (!callerClass.equals("AdaptiveHybrid") && !callerClass.equals("QuickSortTest")) {
            while (true) {
                String cutoffInput = Input.getString("Enter cutoff size (e.g., 10, 20, 50, 100 or 5%, 10%): ").trim();
                try {
                    if (cutoffInput.endsWith("%")) {
                        isPercentage = true;
                        percentageValue = Integer.parseInt(cutoffInput.replace("%", ""));
                        // Handle invalid user input
                        if (percentageValue <= 0 || percentageValue > 100) throw new NumberFormatException();
                    } else {
                        cutoff = Integer.parseInt(cutoffInput);
                        if (cutoff <= 0) throw new NumberFormatException();
                    }
                    break;
                // Exception handling
                } catch (NumberFormatException e) {
                    System.out.println("Invalid cutoff. Enter a positive number or percentage like '10%' or '50'.");
                }
            }
        }

        // 2. Prompt user for pivot strategy 
        while (true) {
            pivotStrategy = Input.getString("Enter pivot strategy (first, last, random, median): ").toLowerCase();
            if (pivotStrategy.equals("first") || pivotStrategy.equals("last") ||
                pivotStrategy.equals("random") || pivotStrategy.equals("median")) break;
            System.out.println("Invalid input. Enter one of: first, last, random, median.");
        }

        // 3. Get number of test runs
        while (true) {
            try {
                int runs = Input.getInt("Enter number of runs for timing test (e.g. 3, 10, 100): ");
                if (runs > 0) {
                    runTimes = runs;
                    EfficiencyTester.runTimes = runs;
                    break;
                } else {
                    System.out.println("Enter a positive number.");
                }
            // Exception handling
            } catch (Exception e) {
                System.out.println("Invalid input. Enter a whole number like 3, 10, or 100.");
            }
        }
    }

    // Detect caller class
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

