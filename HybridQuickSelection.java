import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;
import java.util.Collections;

public class HybridQuickSelection {

    public static int cutoff;
    public static String pivotStrategy;

    public static ArrayList<Integer> hybridQuickSelection(ArrayList<Integer> list, int first, int last) {
        if (first < last) {
            if (last - first + 1 <= cutoff) {
                SelectionSort.selectionSort(list, first, last);
            } else {
                int pivot = QuickSort.pivotList(list, first, last, pivotStrategy);
                hybridQuickSelection(list, first, pivot - 1);
                hybridQuickSelection(list, pivot + 1, last);
            }
        }
        return list;
    }

    public static void measureEfficiency(ArrayList<Integer> list) {
        long totalDuration = 0;
        int runs = 3;

        for (int r = 0; r < runs; r++) {
            ArrayList<Integer> tempList = new ArrayList<>(list);
            long startTime = System.currentTimeMillis();
            hybridQuickSelection(tempList, 0, tempList.size() - 1);
            long endTime = System.currentTimeMillis();
            totalDuration += (endTime - startTime);
        }

        long averageTime = totalDuration / runs;
        System.out.println("Average Time Taken: " + averageTime + " ms over " + runs + " runs.");
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter cutoff size (e.g., 10, 20, 50, 100): ");
        cutoff = scanner.nextInt();
        scanner.nextLine(); // consume newline

        System.out.print("Enter pivot strategy (first, last, random, median): ");
        pivotStrategy = scanner.nextLine().toLowerCase();

        Random rand = new Random();
        int[] itemsPerDay = {20, 300, 4000, 50000, 75000, 100000, 500000};
        String[] days = {"Monday", "Tuesday", "Wednesday", "Thursday", "Friday", "Saturday", "Sunday"};

        for (int d = 0; d < days.length; d++) {
            ArrayList<Integer> dayList = new ArrayList<>();
            for (int i = 0; i < itemsPerDay[d]; i++) {
                int itemID = rand.nextInt(600000 - 1000 + 1) + 1000;
                dayList.add(itemID);
            }

            System.out.println("\n--- " + days[d] + " (Random Order) ---");
            measureEfficiency(dayList);

            System.out.println("\n--- " + days[d] + " (Already Sorted) ---");
            Collections.sort(dayList);
            measureEfficiency(new ArrayList<>(dayList));

            System.out.println("\n--- " + days[d] + " (Reverse Sorted) ---");
            Collections.sort(dayList, Collections.reverseOrder());
            measureEfficiency(new ArrayList<>(dayList));
        }

        scanner.close();
    }
}
