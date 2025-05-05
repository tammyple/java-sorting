package algorithms;

import utils.EfficiencyTester;
import utils.Input;
import utils.ItemDataGenerator;
import utils.SortConfig;

import java.util.ArrayList;
import java.util.Collections;

public class QuickSortTest {

    // Run QuickSort test for each day and scenario
    public static void main(String[] args) {

        SortConfig.promptCommonInputs("QuickSortTest");  

        QuickSort.pivotStrategy = SortConfig.pivotStrategy;

        // Run sorting tests for each day
        for (int d = 0; d < ItemDataGenerator.getNumberOfDays(); d++) {
            ArrayList<Integer> dayList = ItemDataGenerator.generateItemsForDay(d);
            String dayName = ItemDataGenerator.getDayName(d);

            // Random
            EfficiencyTester.measure("QuickSortTest", dayName + " (Random Order)", dayList, "random",
                (list, first, last) -> QuickSort.quickSort(list, first, last));

            // Sorted
            Collections.sort(dayList);
            EfficiencyTester.measure("QuickSortTest", dayName + " (Already Sorted)", dayList, "sorted",
                (list, first, last) -> QuickSort.quickSort(list, first, last));

            // Reverse Sorted
            Collections.sort(dayList, Collections.reverseOrder());
            EfficiencyTester.measure("QuickSortTest", dayName + " (Reverse Sorted)", dayList, "reversed",
                (list, first, last) -> QuickSort.quickSort(list, first, last));
        }

        Input.close();
    }
}
