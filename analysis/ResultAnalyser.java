package analysis;

import java.io.*;
import java.nio.file.*;
import java.util.*;

/**
 * ResultAnalyser reads hybrid_results.csv and compares average performance
 * of different hybrid sorting strategies (e.g., smallenough-selection, mostlysorted-insertion)
 * across the days of the week.
 *
 * It excludes unreliable results (very small cutoffs or invalid timings),
 * groups data by day and strategy, then prints a summary table and saves to CSV.
 */
public class ResultAnalyser {

    // Store average runtime stats per (day + strategy) combination
    static class DailyStat {
        String date;               
        String hybridMethod;       
        List<Long> times = new ArrayList<>();

        public DailyStat(String date, String hybridMethod) {
            this.date = date;
            this.hybridMethod = hybridMethod;
        }

        void addTime(long time) {
            times.add(time);
        }

        double average() {
            return times.stream().mapToLong(Long::longValue).average().orElse(0.0);
        }

        int count() {
            return times.size();
        }

        @Override
        public String toString() {
            return String.format("%-12s | %-25s | Avg: %7.2f ms | N = %d", date, hybridMethod, average(), count());
        }
    }

    public static void main(String[] args) {
        String file = "data/hybrid_results.csv";

        // Stores performance stats keyed by day-strategy (e.g., "Tuesday-smallenough-insertion")
        Map<String, DailyStat> dayMethodMap = new TreeMap<>();

        // Read csv file
        try (BufferedReader reader = Files.newBufferedReader(Paths.get(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                // Skip header or blank lines
                if (line.startsWith("HybridMode") || line.trim().isEmpty()) continue;

                // Parse CSV columns
                String[] p = line.split(",");
                if (p.length < 8) continue;

                String hybridMode = p[0].trim();        // Method like SmallEnough, MostlySorted
                String hybridMethod = p[1].trim();      // Hybrid algorithm like selection, insertion
                String date = p[4].trim();              // Day in the week: Monday, Tuesday, etc.
                int cutoff = Integer.parseInt(p[3].trim());
                long time = Long.parseLong(p[7].trim());

                // Skip low-quality or irrelevant data
                if (cutoff < 0 || time < 0) continue;

                // Format strategy name (e.g., "smallenough-selection")
                String strategyName = (hybridMode + "-" + hybridMethod).toLowerCase();
                String key = date + "-" + strategyName;

                // Store timing for this day-strategy combo
                dayMethodMap.putIfAbsent(key, new DailyStat(date, strategyName));
                dayMethodMap.get(key).addTime(time);
            }

            // Convert to nested structure: { date -> { strategy -> average time } }
            Map<String, Map<String, Double>> table = new TreeMap<>();

            for (DailyStat stat : dayMethodMap.values()) {
                table.putIfAbsent(stat.date, new TreeMap<>());
                table.get(stat.date).put(stat.hybridMethod, stat.average());
            }

            // List of strategies to compare across days
            List<String> strategies = List.of(
                "smallenough-selection", "smallenough-insertion",
                "mostlysorted-selection", "mostlysorted-insertion",
                "custom-adaptive"
            );
            
            // Print header
            System.out.println("\n=== Daily Comparison of Strategies ===");
            System.out.printf("%-12s", "Date");
            for (String method : strategies) {
                System.out.printf(" | %-24s", method);
            }
            System.out.println();

            // Define day order explicitly (not alphabetical)
            List<String> dayOrder = List.of("Monday", "Tuesday", "Wednesday", "Thursday", "Friday", "Saturday", "Sunday");

            // Print each day's data row
            for (String day : dayOrder) {
                System.out.printf("%-12s", day);
                Map<String, Double> strategyMap = table.getOrDefault(day, new HashMap<>());
                for (String method : strategies) {
                    Double avg = strategyMap.get(method);
                    if (avg != null)
                        System.out.printf(" | %7.2f ms               ", avg);
                    else
                        System.out.printf(" | %-24s", "-");
                }
                System.out.println();
            }

            // Export the results as a CSV for plotting or further analysis
            try (PrintWriter out = new PrintWriter("summary_by_day.csv")) {
                out.println("Date," + String.join(",", strategies));
                for (String day : dayOrder) {
                    StringBuilder row = new StringBuilder(day);
                    Map<String, Double> strategyMap = table.getOrDefault(day, new HashMap<>());
                    for (String method : strategies) {
                        Double avg = strategyMap.get(method);
                        row.append(",").append(avg != null ? String.format("%.2f", avg) : "");
                    }
                    out.println(row);
                }
                System.out.println("\nCSV saved as summary_by_day.csv for plotting.");
            }

        } catch (IOException e) {
            System.err.println("Error reading CSV: " + e.getMessage());
        }
    }
}
