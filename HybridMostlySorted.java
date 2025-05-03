import java.util.ArrayList;
import java.util.Collections;

// Implements the "Mostly Sorted" hybrid sorting strategy.
public class HybridMostlySorted {

    public static int cutoff;
    public static String pivotStrategy; // "first", "last", "random" or "median"
    public static String hybridMethod; // "selection" or "insertion"

    // QuickSort only for large sublists (larger than the cutoff value)
    // Smaller sublists are left untouched (mostly sorted), until later
    public static ArrayList<Integer> partialQuickSort(ArrayList<Integer> list, int first, int last) {
        if (first < last) {
            if (last - first + 1 > cutoff) {
                int pivot = QuickSort.pivotList(list, first, last, SortConfig.pivotStrategy);
                partialQuickSort(list, first, pivot - 1);
                partialQuickSort(list, pivot + 1, last);
            }
        }
        return list;
    }

    // After mostly sorted array, apply a final sort for the full list (insertion or selection)
    private static void fullSort(ArrayList<Integer> list, int first, int last) {
        if (hybridMethod.equals("insertion")) {
            InsertionSort.insertionSort(list, first, last);
        } else {
            SelectionSort.selectionSort(list, first, last);
        }
    }
    public static void main(String[] args) {
        // 1. Get final sort type from user input: "selection" or "insertion"
        while (true) {
            hybridMethod = Input.getString("Enter final sort method (selection or insertion): ").toLowerCase();
            // Handle invalid user input
            if (hybridMethod.equals("selection") || hybridMethod.equals("insertion")) break;
            System.out.println("Invalid input. Please enter 'selection' or 'insertion'.");
        }

        // 2. Get cutoff, pivot and run times from SortConfig
        SortConfig.promptCommonInputs();
        pivotStrategy = SortConfig.pivotStrategy;

        //  5. Perform hybrid sort (mostly sorted) for 7 days of item data 
        for (int d = 0; d < ItemDataGenerator.getNumberOfDays(); d++) {
            ArrayList<Integer> dayList = ItemDataGenerator.generateItemsForDay(d);
            String dayName = ItemDataGenerator.getDayName(d);

            // Calculate actual cutoff if user entered a percentage 
            if (SortConfig.isPercentage) {
                SortConfig.cutoff = (int) Math.ceil((SortConfig.percentageValue / 100.0) * dayList.size());
            }

            // Run 3 scenarios per day: random, sorted, reversed
            EfficiencyTester.measure(dayName + " (Random Order)", dayList, "random", (list, first, last) -> {
                partialQuickSort(list, first, last);
                fullSort(list, first, last);
            });

            Collections.sort(dayList);
            EfficiencyTester.measure(dayName + " (Already Sorted)", dayList, "sorted", (list, first, last) -> {
                partialQuickSort(list, first, last);
                fullSort(list, first, last);
            });

            Collections.sort(dayList, Collections.reverseOrder());
            EfficiencyTester.measure(dayName + " (Reverse Sorted)", dayList, "reversed", (list, first, last) -> {
                partialQuickSort(list, first, last);
                fullSort(list, first, last);
            });
        }

        Input.close();
    }
}
