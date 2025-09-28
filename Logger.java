
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public final class Logger {

    private static volatile Logger instance;
    private final String logFilePath = "Logger.txt";

    // private constructor to prevent outside instantiation
    private Logger() {
    }

    // double checked locking for thread safe singleton
    public static Logger getInstance() {
        if (instance == null) {
            synchronized (Logger.class) {
                if (instance == null) {
                    instance = new Logger();
                }
            }
        }
        return instance;
    }

    // log an action
    public void log(String username, String action) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(logFilePath, true))) {
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
            String timestamp = LocalDateTime.now().format(formatter);

            bw.write("[" + timestamp + "] User: " + username + " | Action: " + action);
            bw.newLine();
        } catch (IOException e) {
            System.err.println("Failed to write to log file: " + e.getMessage());
        }
    }
}
