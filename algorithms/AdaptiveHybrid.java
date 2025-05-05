package algorithms;

import utils.EfficiencyTester;
import utils.Input;
import utils.ItemDataGenerator;
import utils.SortConfig;

import java.util.ArrayList;
import java.util.Collections;

public class AdaptiveHybrid {

    public static void adaptiveSort(ArrayList<Integer> list, int first, int last) {
        int size = last - first + 1;

        if (size <= 100) {
            // SmallEnough + Selection
            SelectionSort.selectionSort(list, first, last);
        } else if (size <= 1000) {
            // SmallEnough + Insertion
            InsertionSort.insertionSort(list, first, last);
        } else {
            // MostlySorted + Insertion
            partialQuickSort(list, first, last, 50); // cutoff = 50
            InsertionSort.insertionSort(list, first, last);
        }
    }

    // Performs partial quicksort only for segments larger than cutoff
    public static void partialQuickSort(ArrayList<Integer> list, int first, int last, int cutoff) {
        if (first < last) {
            if (last - first + 1 > cutoff) {
                int pivot = QuickSort.pivotList(list, first, last, "random"); // fixed strategy
                partialQuickSort(list, first, pivot - 1, cutoff);
                partialQuickSort(list, pivot + 1, last, cutoff);
            }
        }
    }

    public static void main(String[] args) {
        SortConfig.promptCommonInputs("AdaptiveHybrid");

        for (int d = 0; d < ItemDataGenerator.getNumberOfDays(); d++) {
            ArrayList<Integer> dayList = ItemDataGenerator.generateItemsForDay(d);
            String dayName = ItemDataGenerator.getDayName(d);

            //Random order
            EfficiencyTester.measure("AdaptiveHybrid", dayName + " (Random Order)", new ArrayList<>(dayList), "random", new EfficiencyTester.SortingFunction() {
                @Override
                public void sort(ArrayList<Integer> list, int first, int last) {
                    adaptiveSort(list, first, last);
                }
            });

            // Sorted order
            ArrayList<Integer> sortedList = new ArrayList<>(dayList);
            Collections.sort(sortedList);
            EfficiencyTester.measure("AdaptiveHybrid", dayName + " (Already Sorted)", sortedList, "sorted", new EfficiencyTester.SortingFunction() {
                @Override
                public void sort(ArrayList<Integer> list, int first, int last) {
                    adaptiveSort(list, first, last);
                }
            });
            
            // Reverse-Sorted order
            ArrayList<Integer> reversedList = new ArrayList<>(dayList);
            Collections.sort(reversedList, Collections.reverseOrder());
            EfficiencyTester.measure("AdaptiveHybrid", dayName + " (Reverse Sorted)", reversedList, "reversed", new EfficiencyTester.SortingFunction() {
                @Override
                public void sort(ArrayList<Integer> list, int first, int last) {
                    adaptiveSort(list, first, last);
                }
            });
        }

        Input.close();
    }
}
