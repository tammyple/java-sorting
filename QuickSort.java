import java.util.ArrayList;
import java.util.Random;

// QuickSort implementation with different pivot strategies
public class QuickSort {
    
    public static ArrayList<Integer> quickSort(ArrayList<Integer> list, int first, int last, String pivotStrategy) {
        System.out.println("quick sort");
        if (first < last) {
            int pivot = pivotList(list, first, last, pivotStrategy);
            quickSort(list, first, pivot - 1, pivotStrategy);
            quickSort(list, pivot + 1, last, pivotStrategy);
        } 
        System.out.println("Final array: " + list);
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
                if ((a > b) != (a > c))
                    pivotIndex = first;
                else if ((b > a) != (b > c))
                    pivotIndex = middle;
                else
                    pivotIndex = last;
                break;
            default:
                pivotIndex = last; // fallback
        }

        // Move pivot to the end (last element)
        int pivot = list.get(pivotIndex);
        list.set(pivotIndex, list.get(last));
        list.set(last, pivot);

        int i = first - 1;
        for (int j = first; j < last; j++) {
            if (list.get(j) <= pivot) {
                i++;
                // Swap list[i] and list[j]
                int temp = list.get(i);
                list.set(i, list.get(j));
                list.set(j, temp);
            }
        }
        // Swap list[i+1] and list[last] (put pivot in correct place)
        int temp = list.get(i + 1);
        list.set(i + 1, list.get(last));
        list.set(last, temp);

        // Return pivot position
        return i + 1;
    }

}


