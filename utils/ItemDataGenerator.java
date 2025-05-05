package utils;

import java.util.ArrayList;
import java.util.Random;

// Data generation for items produced per day, with IDs
public class ItemDataGenerator {

    private static final int[] itemsPerDay = {20, 300, 4000, 50000, 75000, 100000, 500000};
    private static final String[] days = {"Monday", "Tuesday", "Wednesday", "Thursday", "Friday", "Saturday", "Sunday"};

    // Generate a list of random item IDs (1000 to 600000) for a specific day index
    public static ArrayList<Integer> generateItemsForDay(int index) {
        ArrayList<Integer> list = new ArrayList<>();
        Random rand = new Random();
        for (int i = 0; i < itemsPerDay[index]; i++) {
            int itemID = rand.nextInt(600000 - 1000 + 1) + 1000;
            list.add(itemID);
        }
        return list;
    }

    public static String getDayName(int index) {
        return days[index];
    }

    public static int getNumberOfDays() {
        return days.length;
    }

    public static String[] getDays() {
        return days;
    }
} 
