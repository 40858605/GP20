package report;

/*
- Unit tests for application failure handling and edge-case branches.
- Verifies missing JDBC driver handling, disconnect errors, SQL exception
- handling in menu methods, city population display, and empty/null
- population breakdown output.
 */

import com.napier.sem.App;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;

import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class FailHandleUnitTest {

    // Helper: creates a Connection proxy that throws SQLException on JDBC calls
    private Connection createFailingConnection() {
        return (Connection) Proxy.newProxyInstance(
                Connection.class.getClassLoader(),
                new Class<?>[]{Connection.class},
                (proxy, method, args) -> {
                    for (Class<?> ex : method.getExceptionTypes()) {
                        if (SQLException.class.isAssignableFrom(ex)) {
                            throw new SQLException("Simulated database failure");
                        }
                    }
                    if ("toString".equals(method.getName())) {
                        return "FailingConnectionProxy";
                    }
                    if ("equals".equals(method.getName())) {
                        return proxy == args[0];
                    }
                    if ("hashCode".equals(method.getName())) {
                        return System.identityHashCode(proxy);
                    }
                    return null;
                }
        );
    }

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

    // Covers App.connect() catch (ClassNotFoundException e)
    @Test
    void testMissingSqlDriver() throws Exception {
        App app = new App();

        String output = captureOutput(() ->
                app.connect("127.0.0.1:1", 0, "com.invalid.NonExistentDriver"));

        assertNull(app.con);
        assertTrue(output.contains("Could not load SQL driver"));
    }

    // Covers App.disconnect() null check branch (line 63) and catch (Exception e) (lines 66-67)
    @Test
    void testDisconnectNullAndException() throws Exception {
        App app = new App();

        // Branch 1: con == null
        app.disconnect();

        // Branch 2: con.close() throws SQLException
        app.con = createFailingConnection();
        String output = captureOutput(app::disconnect);

        assertTrue(output.contains("Error closing connection to database"));
    }

    // Covers cityMenu cases 9 & 10 SQLException catch blocks + databaseError() (lines 861-862)
    @Test
    void testCityMenuSqlExceptions() throws Exception {
        Method cityMenu = App.class.getDeclaredMethod(
                "cityMenu", Scanner.class, Connection.class, CityReports.class);
        cityMenu.setAccessible(true);

        // Case 9 (country + N), Case 10 (district + N), Case 0 (back)
        Scanner scanner = new Scanner("9\nUnited Kingdom\n5\n10\nScotland\n5\n0\n");
        Connection failingCon = createFailingConnection();

        String output = captureOutput(() ->
                cityMenu.invoke(null, scanner, failingCon, new CityReports()));

        assertTrue(output.contains("Database error: Simulated database failure"));
    }

    // Covers capitalMenu cases 4, 5 & 6 SQLException catch blocks + databaseError()
    @Test
    void testCapitalMenuSqlExceptions() throws Exception {
        Method capitalMenu = App.class.getDeclaredMethod(
                "capitalMenu",
                Scanner.class,
                Connection.class,
                CityReports.class,
                CapitalCityReports.class);
        capitalMenu.setAccessible(true);

        // Case 4 (N), Case 5 (continent + N), Case 6 (region + N), Case 0 (back)
        Scanner scanner = new Scanner("4\n5\n5\nAsia\n5\n6\nEastern Asia\n5\n0\n");
        Connection failingCon = createFailingConnection();

        String output = captureOutput(() ->
                capitalMenu.invoke(null, scanner, failingCon, new CityReports(), new CapitalCityReports()));

        assertTrue(output.contains("Database error: Simulated database failure"));
    }

    // Covers populationMenu case 9 else branch (lines 664-667) when city is found
    @Test
    void testPopulationMenuCityFound() throws Exception {
        Method populationMenu = App.class.getDeclaredMethod(
                "populationMenu",
                Scanner.class,
                Connection.class,
                CountryReports.class,
                CityReports.class);
        populationMenu.setAccessible(true);

        CityReports stubCityReports = new CityReports() {
            @Override
            public Long getPopulationOfCity(Connection con, String city) {
                return 7285000L;
            }
        };

        // Case 9 (valid city), Case 0 (back)
        Scanner scanner = new Scanner("9\nLondon\n0\n");

        String output = captureOutput(() ->
                populationMenu.invoke(null, scanner, null, new CountryReports(), stubCityReports));

        assertTrue(output.contains("Total Population of London:"));
    }

    // Covers printBreakdownResults() null and empty checks (lines 797-799)
    @Test
    void testPrintBreakdownResultsNullAndEmpty() throws Exception {
        Method printBreakdown = App.class.getDeclaredMethod("printBreakdownResults", List.class);
        printBreakdown.setAccessible(true);

        String nullOutput = captureOutput(() -> printBreakdown.invoke(null, (Object) null));
        String emptyOutput = captureOutput(() -> printBreakdown.invoke(null, Collections.emptyList()));

        assertTrue(nullOutput.contains("No population breakdown data found."));
        assertTrue(emptyOutput.contains("No population breakdown data found."));
    }
}