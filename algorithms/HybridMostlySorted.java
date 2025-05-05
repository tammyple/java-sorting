package algorithms;

import utils.EfficiencyTester;
import utils.Input;
import utils.ItemDataGenerator;
import utils.SortConfig;

import java.util.ArrayList;
import java.util.Collections;

// Implements the "Mostly Sorted" hybrid sorting strategy.
public class HybridMostlySorted {

    public static int cutoff;
    public static String pivotStrategy;  // "first", "last", "random", or "median"
    public static String hybridMethod;   // "selection" or "insertion"

    // Performs partial QuickSort only for large sublists (larger than cutoff)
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

    // Applies the final sort (either insertion or selection) on the entire list
    private static void fullSort(ArrayList<Integer> list, int first, int last) {
        if (hybridMethod.equals("insertion")) {
            InsertionSort.insertionSort(list, first, last);
        } else {
            SelectionSort.selectionSort(list, first, last);
        }
    }

    public static void main(String[] args) {
        // Step 1: Get final sorting method from user
        while (true) {
            hybridMethod = Input.getString("Enter final sort method (selection or insertion): ").toLowerCase();
            if (hybridMethod.equals("selection") || hybridMethod.equals("insertion")) break;
            System.out.println("Invalid input. Please enter 'selection' or 'insertion'.");
        }

        // Step 2: Prompt for pivot strategy and cutoff
        SortConfig.promptCommonInputs("HybridMostlySorted");
        pivotStrategy = SortConfig.pivotStrategy;

        // Step 3: Run hybrid sort on item data for each day (random, sorted, reversed)
        for (int d = 0; d < ItemDataGenerator.getNumberOfDays(); d++) {
            ArrayList<Integer> dayList = ItemDataGenerator.generateItemsForDay(d);
            String dayName = ItemDataGenerator.getDayName(d);

            // Recalculate cutoff if it's a percentage
            if (SortConfig.isPercentage) {
                SortConfig.cutoff = (int) Math.ceil((SortConfig.percentageValue / 100.0) * dayList.size());
            }

            // Random order
            EfficiencyTester.measure("HybridMostlySorted", dayName + " (Random Order)", new ArrayList<>(dayList), "random", (list, first, last) -> {
                partialQuickSort(list, first, last);
                fullSort(list, first, last);
            });

            // Already sorted
            ArrayList<Integer> sortedList = new ArrayList<>(dayList);
            Collections.sort(sortedList);
            EfficiencyTester.measure("HybridMostlySorted", dayName + " (Already Sorted)", sortedList, "sorted", (list, first, last) -> {
                partialQuickSort(list, first, last);
                fullSort(list, first, last);
            });

            // Reverse sorted
            ArrayList<Integer> reversedList = new ArrayList<>(dayList);
            Collections.sort(reversedList, Collections.reverseOrder());
            EfficiencyTester.measure("HybridMostlySorted", dayName + " (Reverse Sorted)", reversedList, "reversed", (list, first, last) -> {
                partialQuickSort(list, first, last);
                fullSort(list, first, last);
            });
        }

        Input.close();
    }
}




