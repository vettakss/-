package laba43;

import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;

public class ExceptionLogger {

    private static final String LOG_PATH = "log.txt";

    public static void logException(Exception e) {
        try (FileWriter writer = new FileWriter(LOG_PATH, true)) {
            writer.write("[" + LocalDateTime.now() + "] " + e.getClass().getSimpleName()
                    + ": " + e.getMessage() + "\n");
        } catch (IOException ignore) {
        }
    }
}
