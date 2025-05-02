
import java.io.*;
import java.util.*;

/**
 * ResultAnalyzer provides sorting performance results from results.csv.
 * It calculates average time and standard deviation per configuration,
 * then it detects unstable results, and ranks best-performing strategies.
 */
public class ResultAnalyzer {

    // Helper class to store and compute stats for each configuration
    static class Stat {
        String hybridMethod;
        String pivotStrategy;
        int cutoff;
        int runTimes;
        List<Long> times = new ArrayList<>();

        public Stat(String hybridMethod, String pivotStrategy, int cutoff, int runTimes) {
            this.hybridMethod = hybridMethod;
            this.pivotStrategy = pivotStrategy;
            this.cutoff = cutoff;
            this.runTimes = runTimes;
        }

        void addTime(long time) {
            times.add(time);
        }

        double average() {
            return times.stream().mapToLong(Long::longValue).average().orElse(0.0);
        }

        double stdDev() {
            double avg = average();
            return Math.sqrt(times.stream().mapToDouble(t -> Math.pow(t - avg, 2)).sum() / times.size());
        }

        boolean isUnstable(double threshold) {
            return stdDev() > threshold;
        }

        public String toString() {
            return String.format("Method: %-10s | Pivot: %-7s | Cutoff: %3d | Runs: %3d | Avg Time: %7.2f ms | StdDev: %7.2f%s",
                hybridMethod, pivotStrategy, cutoff, runTimes, average(), stdDev(),
                isUnstable(5.0) ? "  <-- Unstable" : ""); // Flag unstable with threshold 5ms
        }
    }

    public static void main(String[] args) {
        String file = "results.csv";
        Map<String, Stat> map = new LinkedHashMap<>();

        // Read results from CSV
        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line = reader.readLine(); // skip header

            while ((line = reader.readLine()) != null) {
                String[] p = line.split(",");
                if (p.length < 7) continue;

                String hybridMethod = p[0];
                String pivot = p[1];
                int cutoff = Integer.parseInt(p[2]);
                int runTimes = Integer.parseInt(p[5]);
                long time = Long.parseLong(p[6]);

                String key = hybridMethod + "-" + pivot + "-" + cutoff + "-" + runTimes;
                map.putIfAbsent(key, new Stat(hybridMethod, pivot, cutoff, runTimes));
                map.get(key).addTime(time);
            }

            // Print all results
            System.out.println("=== Hybrid Algorithm Performance Summary ===");
            for (Stat stat : map.values()) {
                System.out.println(stat);
            }

            // Sort by average time and display best performers
            System.out.println("\n=== Top 5 Fastest Configurations ===");
            map.values().stream()
                .sorted(Comparator.comparingDouble(Stat::average))
                .limit(5)
                .forEach(System.out::println);

        } catch (IOException e) {
            System.err.println("Error reading CSV: " + e.getMessage());
        }
    }
}
