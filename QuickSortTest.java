import java.util.ArrayList;
import java.util.Collections;

public class QuickSortTest {

    // Run standalone QuickSort test for each day and scenario
    public static void main(String[] args) {
        String pivotStrategy;

        // Prompt user for pivot strategy
        while (true) {
            pivotStrategy = Input.getString("Enter pivot strategy (first, last, random, median): ").toLowerCase();
            if (pivotStrategy.equals("first") || pivotStrategy.equals("last") ||
                pivotStrategy.equals("random") || pivotStrategy.equals("median")) break;
            System.out.println("Invalid input. Try: first, last, random, or median.");
        }

        // Prompt for runTimes
        while (true) {
            try {
                int runs = Input.getInt("Enter number of timing test runs (e.g. 3, 10, 100): ");
                if (runs > 0) {
                    EfficiencyTester.runTimes = runs;
                    break;
                }
                System.out.println("Please enter a positive number.");
            } catch (Exception e) {
                System.out.println("Invalid input. Enter a number like 3, 10, or 100.");
            }
        }

        // Run sorting tests for each day
        for (int d = 0; d < ItemDataGenerator.getNumberOfDays(); d++) {
            ArrayList<Integer> dayList = ItemDataGenerator.generateItemsForDay(d);
            String dayName = ItemDataGenerator.getDayName(d);

            // Random
            EfficiencyTester.measure(dayName + " (Random Order)", dayList, "random",
                (list, first, last) -> QuickSort.quickSort(list, first, last, SortConfig.pivotStrategy));

            // Sorted
            Collections.sort(dayList);
            EfficiencyTester.measure(dayName + " (Already Sorted)", dayList, "sorted",
                (list, first, last) -> QuickSort.quickSort(list, first, last, SortConfig.pivotStrategy));

            // Reverse Sorted
            Collections.sort(dayList, Collections.reverseOrder());
            EfficiencyTester.measure(dayName + " (Reverse Sorted)", dayList, "reversed",
                (list, first, last) -> QuickSort.quickSort(list, first, last, SortConfig.pivotStrategy));
        }

        Input.close();
    }
}
