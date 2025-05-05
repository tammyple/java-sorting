package analysis;

import java.io.*;
import java.util.*;

public class QuickSortRunAnalyser {

    static class Stat {
        int runTimes;
        List<Long> times = new ArrayList<>();

        Stat(int runTimes) {
            this.runTimes = runTimes;
        }

        void add(long time) {
            times.add(time);
        }

        double average() {
            return times.stream().mapToLong(Long::longValue).average().orElse(0.0);
        }

        double stdDev() {
            double avg = average();
            return Math.sqrt(times.stream().mapToDouble(t -> Math.pow(t - avg, 2)).sum() / times.size());
        }

        @Override
        public String toString() {
            return String.format("RunTimes: %3d | Samples: %2d | Avg: %7.2f ms | StdDev: %7.2f",
                runTimes, times.size(), average(), stdDev());
        }
    }

    public static void main(String[] args) {
        String filePath = "data/quicksort_results.csv";
        Map<Integer, Stat> map = new TreeMap<>();

        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
            String line = reader.readLine(); // skip header

            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length < 7 || !parts[0].equals("quick")) continue;

                int runTimes = Integer.parseInt(parts[5]);
                long time = Long.parseLong(parts[6]);

                map.putIfAbsent(runTimes, new Stat(runTimes));
                map.get(runTimes).add(time);
            }

            System.out.println("=== QuickSort Iteration Stability Analysis ===");
            for (Stat stat : map.values()) {
                System.out.println(stat);
            }

        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
        }
    }
}

