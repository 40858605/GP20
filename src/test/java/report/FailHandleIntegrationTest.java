package report;

/*
- Integration tests for application database connection failure handling.
- Verifies that the application handles unavailable database connections
- and thread interruptions during connection retry delays.
 */

import com.napier.sem.App;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class FailHandleIntegrationTest {

    // Helper: captures System.out output during a runnable
    private String captureOutput(ThrowingRunnable action) throws Exception {
        PrintStream originalOut = System.out;
        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
        try {
            System.setOut(new PrintStream(outputStream));
            action.run();
        } finally {
            System.setOut(originalOut);
        }
        return outputStream.toString();
    }

    @FunctionalInterface
    private interface ThrowingRunnable {
        void run() throws Exception;
    }

    // IT09: Application handles database connection failure
    @Test
    void testDatabaseConnectionFailure() {
        App app = new App();

        // Attempt to connect using an unavailable database port
        app.connect("127.0.0.1:1", 0);

        // Verify that the connection was not established
        assertNull(app.con,
                "Application should not establish a connection when the database is unavailable.");
    }

    // Covers App.connect() catch (InterruptedException ie) (lines 55-56)
    @Test
    void testDatabaseConnectionInterrupted() throws Exception {
        App app = new App();

        String output = captureOutput(() -> {
            // Pre-interrupt current thread so Thread.sleep triggers InterruptedException
            Thread.currentThread().interrupt();
            app.connect("127.0.0.1:1", 1);
            Thread.interrupted(); // Ensure interrupt flag is cleared
        });

        assertNull(app.con);
        assertTrue(output.contains("Thread interrupted? Should not happen."));
    }
}