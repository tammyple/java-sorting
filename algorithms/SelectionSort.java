package algorithms;

import java.util.ArrayList;

// Implements Selection Sort on a sublist from element 'first' to 'last'.
public class SelectionSort {
    public static void selectionSort(ArrayList<Integer> list, int first, int last) {
        for (int i = first; i <= last; i++) {
            int minIndex = i;
            for (int j = i + 1; j <= last; j++) {
                // Find min in list(j to last)
                if (list.get(j) < list.get(minIndex)) {
                    minIndex = j;
                }
            }
            // Swap i with min
            if (i != minIndex) {
                int temp = list.get(i);
                list.set(i, list.get(minIndex));
                list.set(minIndex, temp);
            }
        }
    }
}