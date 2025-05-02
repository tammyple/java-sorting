import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.io.File;

// Logs the result of each sort run to a CSV file
public class ResultLogger {

    private static final String FILE_NAME = "results.csv";
    private static boolean headerWritten = false;

    public static void log(String hybridMethod, String pivotStrategy, int cutoff, String day, String orderType, int runTimes, long avgTime) {
        try {
            File file = new File(FILE_NAME);
            // Creates a new file if not exists
            boolean isNewFile = file.createNewFile(); 

            PrintWriter writer = new PrintWriter(new FileWriter(FILE_NAME, true));

            // Write header only once per program execution and only if it's a new file
            if (!headerWritten && isNewFile) {
                writer.println("HybridMethod,PivotStrategy,Cutoff,Day,OrderType,RunTimes,AverageTime(ms)");
                headerWritten = true;
            }

            //Append a new line to the CSV file with details of each test run
            writer.printf("%s,%s,%d,%s,%s,%d,%d%n", hybridMethod, pivotStrategy, cutoff, day, orderType, runTimes, avgTime);

            writer.close();
        // Exception handling    
        } catch (IOException e) {
            System.out.println("Error writing to CSV: " + e.getMessage());
        }
    }
}

