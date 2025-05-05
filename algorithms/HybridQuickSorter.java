package algorithms;

import utils.EfficiencyTester;
import utils.Input;
import utils.ItemDataGenerator;
import utils.SortConfig;

import java.util.ArrayList;
import java.util.Collections;

public class HybridQuickSorter {

    // Global settings set by user input
    public static int cutoff;
    public static String pivotStrategy;
    public static String hybridMethod; // "selection" or "insertion"

    // Hybrid quick sort: switch to insertion or selection sort if sublist is "small enough"
    public static ArrayList<Integer> hybridQuickSort(ArrayList<Integer> list, int first, int last) {
        if (first < last) {
            // If the sublist is small enough, use the chosen simple sort method
            if (last - first + 1 <= cutoff) {
                if (hybridMethod.equals("insertion")) {
                    InsertionSort.insertionSort(list, first, last);
                } else {
                    SelectionSort.selectionSort(list, first, last);
                }
            } else {
                // Otherwise continue quicksorting with the chosen pivot strategy
                int pivot = QuickSort.pivotList(list, first, last, SortConfig.pivotStrategy);
                hybridQuickSort(list, first, pivot - 1);
                hybridQuickSort(list, pivot + 1, last);
            }
        }
        return list;
    }

    public static void main(String[] args) {
        //  1. Prompt user for hybrid method : "selection" or "insertion"
        while (true) {
            hybridMethod = Input.getString("Enter hybrid method (selection or insertion): ").toLowerCase();
            // Handle invalid user input
            if (hybridMethod.equals("selection") || hybridMethod.equals("insertion")) break;
            System.out.println("Invalid input. Please enter 'selection' or 'insertion'.");
        }

        // 2. Get cutoff, pivot and run times from SortConfig
        SortConfig.promptCommonInputs("HybridQuickSorter");
        pivotStrategy = SortConfig.pivotStrategy;

        //  3. Perform hybrid sort tests (small enough) for 7 days of item data 
        for (int d = 0; d < ItemDataGenerator.getNumberOfDays(); d++) {
            ArrayList<Integer> dayList = ItemDataGenerator.generateItemsForDay(d);
            String dayName = ItemDataGenerator.getDayName(d);

            // Calculate actual cutoff if user entered a percentage 
            if (SortConfig.isPercentage) {
                SortConfig.cutoff = (int) Math.ceil((SortConfig.percentageValue / 100.0) * dayList.size());
            }

            // Run 3 scenarios per day: random, sorted, reversed
            EfficiencyTester.measure("HybridQuickSorter", dayName + " (Random Order)", dayList, "random", HybridQuickSorter::hybridQuickSort);

            Collections.sort(dayList);
            EfficiencyTester.measure("HybridQuickSorter", dayName + " (Already Sorted)", dayList, "sorted", HybridQuickSorter::hybridQuickSort);

            Collections.sort(dayList, Collections.reverseOrder());
            EfficiencyTester.measure("HybridQuickSorter", dayName + " (Reverse Sorted)", dayList, "reversed", HybridQuickSorter::hybridQuickSort);
        }

        // Close input stream
        Input.close();
    }
}


