package algorithms;

import java.util.ArrayList;

// Implements Insertion Sort on a sublist of integers from 'first' to 'last'.
public class InsertionSort {
    public static void insertionSort(ArrayList<Integer> list, int first, int last) {
        for (int i = first + 1; i <= last; i++) {
            int key = list.get(i);
            int j = i - 1;
            // Shift elements greater than key to the right
            while (j >= first && list.get(j) > key) {
                list.set(j + 1, list.get(j));
                // j go backward to check more item on the left
                j--;
            }
            list.set(j + 1, key);
        }
    }
} 
