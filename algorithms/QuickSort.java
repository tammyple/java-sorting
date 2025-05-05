package algorithms;

import java.util.ArrayList;
import java.util.Random;

// QuickSort implementation with static pivot strategy
public class QuickSort {

    public static String pivotStrategy;

    public static ArrayList<Integer> quickSort(ArrayList<Integer> list, int first, int last) {
        if (first < last) {
            int pivot = pivotList(list, first, last, pivotStrategy);
            quickSort(list, first, pivot - 1);
            quickSort(list, pivot + 1, last);
        }
        return list;
    }

    public static int pivotList(ArrayList<Integer> list, int first, int last, String pivotStrategy) {
        int pivotIndex;
        // Determine pivot index: first, last, random, or median-of-three (first, middle, last element)
        switch (pivotStrategy) {
            case "first":
                pivotIndex = first;
                break;
            case "last":
                pivotIndex = last;
                break;
            case "random":
                pivotIndex = new Random().nextInt(last - first + 1) + first;
                break;
            case "median":
                int middle = (first + last) / 2;
                int a = list.get(first);
                int b = list.get(middle);
                int c = list.get(last);
                if ((a > b) != (a > c)) pivotIndex = first;
                else if ((b > a) != (b > c)) pivotIndex = middle;
                else pivotIndex = last;
                break;
            default:
                pivotIndex = last;
        }

        int pivot = list.get(pivotIndex);
        list.set(pivotIndex, list.get(last));
        list.set(last, pivot);

        int i = first - 1;
        for (int j = first; j < last; j++) {
            if (list.get(j) <= pivot) {
                i++;
                int temp = list.get(i);
                list.set(i, list.get(j));
                list.set(j, temp);
            }
        }

        int temp = list.get(i + 1);
        list.set(i + 1, list.get(last));
        list.set(last, temp);

        return i + 1;
    }
}

