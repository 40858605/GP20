package report;

/*
 * Unit tests for CountryReports.
 * Verifies database report methods handle null connections correctly,
 * including country reports, population breakdowns and population calculations.
 * Also tests printResults() with null, empty, normal and null-containing lists
 * to ensure the methods handle edge cases without crashing.
 */

import com.napier.sem.Country;
import com.napier.sem.PopulationBreakdown;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import java.util.ArrayList;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;
import java.lang.reflect.Proxy;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class CountryReportsTest {
    static CountryReports countryReports;

    @BeforeAll
    static void init() {
        countryReports = new CountryReports();
    }

    // DATABASE METHODS: NULL CONNECTION TESTS

    @Test //Issue #3 phone-myint-myat-307
    void testGetAllCountriesByPopulationNullConnection() {
        List<Country> countries = countryReports.getAllCountriesByPopulation(null);
        assertNotNull(countries, "List should not be null when connection is null.");
        assertTrue(countries.isEmpty(), "List should be empty when connection is null.");
    }

    @Test //Issue #4 phone-myint-myat-307
    void testGetCountriesInContinentByPopulationNullConnection() {
        List<Country> countries = countryReports.getCountriesInContinentByPopulation(null, "Asia");
        assertNotNull(countries);
        assertTrue(countries.isEmpty());
    }

    @Test //Issue#9: 40858605
    void testGetTopNCountriesByPopulationNullConnection() {
        List<Country> countries = countryReports.getTopNCountriesByPopulation(null, 10);
        assertNotNull(countries);
        assertTrue(countries.isEmpty());
    }

    @Test //Issue#10: 40858605
    void testGetTopNCountriesInContinentByPopulationNullConnection() {
        List<Country> countries = countryReports.getTopNCountriesInContinentByPopulation(null, "Europe", 5);
        assertNotNull(countries);
        assertTrue(countries.isEmpty());
    }

    @Test //Issue#11: 40858605
    void testGetTopNCountriesInRegionByPopulationNullConnection() {
        List<Country> countries = countryReports.getTopNCountriesInRegionByPopulation(null, "Southeast Asia", 5);
        assertNotNull(countries);
        assertTrue(countries.isEmpty());
    }

    @Test //Issue #5 phone-myint-myat-307
    void testGetCountriesInRegionByPopulationNullConnection() {
        List<Country> countries = countryReports.getCountriesInRegionByPopulation(null, "Middle East");
        assertNotNull(countries);
        assertTrue(countries.isEmpty());
    }

    @Test //Issue #6 phone-myint-myat-307
    void testGetUrbanRuralByContinentNullConnection() {
        List<PopulationBreakdown> breakdown = countryReports.getUrbanRuralByContinent(null);
        assertNotNull(breakdown);
        assertTrue(breakdown.isEmpty());
    }

    @Test //Issue #7 phone-myint-myat-307
    void testGetUrbanRuralByRegionNullConnection() {
        List<PopulationBreakdown> breakdown = countryReports.getUrbanRuralByRegion(null);
        assertNotNull(breakdown);
        assertTrue(breakdown.isEmpty());
    }

    @Test //Issue #8    phone-myint-myat-307
    void testGetUrbanRuralByCountryNullConnection() {
        List<PopulationBreakdown> breakdown = countryReports.getUrbanRuralByCountry(null);
        assertNotNull(breakdown);
        assertTrue(breakdown.isEmpty());
    }

    @Test //Issue #30 phone-myint-myat-307
    void testGetTotalPopulationOfRegionNullConnection() {
        long pop = countryReports.getTotalPopulationOfRegion(null, "Southeast Asia");
        assertEquals(0, pop, "Population should return 0 if connection is null.");
    }

    @Test //Issue#31: 40858605
    void testGetTotalPopulationOfCountryNullConnection() {
        long pop = countryReports.getTotalPopulationOfCountry(null, "Myanmar");
        assertEquals(0, pop, "Population should return 0 if connection is null.");
    }

    @Test // Issue #28 winhponeemyat202104-del
    void testGetTotalWorldPopulationNullConnection() {
        long pop = countryReports.getTotalWorldPopulation(null);
        assertEquals(0, pop, "Population should return 0 if connection is null.");
    }

    @Test //Issue #29 winhponeemyat202104-del
    void testGetTotalPopulationOfContinentNullConnection() {
        long pop = countryReports.getTotalPopulationOfContinent(null, "Asia");
        assertEquals(0, pop, "Population should return 0 if connection is null.");
    }

    // PRINT METHODS: EDGE CASE TESTS
    @Test
    void printResultsTestNull() {
        // Tests if method correctly catches a null list without crashing
        CountryReports.printResults(null);
    }

    @Test
    void printResultsTestEmpty() {
        // Tests if method correctly handles an empty list
        List<Country> countries = new ArrayList<>();
        CountryReports.printResults(countries);
    }

    @Test
    void printResultsTestContainsNull() {
        // Tests if method correctly skips a null object inside the list
        List<Country> countries = new ArrayList<>();
        countries.add(null);
        CountryReports.printResults(countries);
    }

    @Test
    void printResultsTestNormal() {
        // Tests normal printing functionality
        List<Country> countries = new ArrayList<>();
        Country country = new Country("MMR", "Myanmar", "Asia", "Southeast Asia", 54409800, "Naypyidaw");
        countries.add(country);
        CountryReports.printResults(countries);
    }

    // Helper: creates a mock Connection whose ResultSet.next() either throws SQLException or returns false
    private Connection createMockConnection(boolean throwSqlException) {
        ResultSet mockResultSet = (ResultSet) Proxy.newProxyInstance(
                ResultSet.class.getClassLoader(),
                new Class<?>[]{ResultSet.class},
                (proxy, method, args) -> {
                    if ("next".equals(method.getName())) {
                        if (throwSqlException) {
                            throw new SQLException("Simulated SQL error");
                        }
                        return false;
                    }
                    return null;
                }
        );

        PreparedStatement mockPreparedStatement = (PreparedStatement) Proxy.newProxyInstance(
                PreparedStatement.class.getClassLoader(),
                new Class<?>[]{PreparedStatement.class},
                (proxy, method, args) -> {
                    if ("executeQuery".equals(method.getName())) {
                        return mockResultSet;
                    }
                    return null;
                }
        );

        Statement mockStatement = (Statement) Proxy.newProxyInstance(
                Statement.class.getClassLoader(),
                new Class<?>[]{Statement.class},
                (proxy, method, args) -> {
                    if ("executeQuery".equals(method.getName())) {
                        return mockResultSet;
                    }
                    return null;
                }
        );

        return (Connection) Proxy.newProxyInstance(
                Connection.class.getClassLoader(),
                new Class<?>[]{Connection.class},
                (proxy, method, args) -> {
                    if ("createStatement".equals(method.getName())) {
                        return mockStatement;
                    }
                    if ("prepareStatement".equals(method.getName())) {
                        return mockPreparedStatement;
                    }
                    return null;
                }
        );
    }

    // Covers all 13 catch (SQLException e) blocks and try-with-resources exception paths
    @Test
    void testAllReportMethodsHandleSqlException() {
        Connection failingCon = createMockConnection(true);

        assertTrue(countryReports.getAllCountriesByPopulation(failingCon).isEmpty());
        assertTrue(countryReports.getCountriesInContinentByPopulation(failingCon, "Asia").isEmpty());
        assertTrue(countryReports.getCountriesInRegionByPopulation(failingCon, "Southeast Asia").isEmpty());
        assertTrue(countryReports.getUrbanRuralByContinent(failingCon).isEmpty());
        assertTrue(countryReports.getUrbanRuralByRegion(failingCon).isEmpty());
        assertTrue(countryReports.getUrbanRuralByCountry(failingCon).isEmpty());
        assertTrue(countryReports.getTopNCountriesByPopulation(failingCon, 5).isEmpty());
        assertTrue(countryReports.getTopNCountriesInContinentByPopulation(failingCon, "Asia", 5).isEmpty());
        assertTrue(countryReports.getTopNCountriesInRegionByPopulation(failingCon, "Southeast Asia", 5).isEmpty());

        assertEquals(0, countryReports.getTotalWorldPopulation(failingCon));
        assertEquals(0, countryReports.getTotalPopulationOfContinent(failingCon, "Asia"));
        assertEquals(0, countryReports.getTotalPopulationOfRegion(failingCon, "Southeast Asia"));
        assertEquals(0, countryReports.getTotalPopulationOfCountry(failingCon, "Myanmar"));
    }

    // Covers rset.next() == false and fallback return 0 in total population methods
    @Test
    void testTotalPopulationMethodsEmptyResultSet() {
        Connection emptyResultCon = createMockConnection(false);

        assertEquals(0, countryReports.getTotalWorldPopulation(emptyResultCon));
        assertEquals(0, countryReports.getTotalPopulationOfContinent(emptyResultCon, "Asia"));
        assertEquals(0, countryReports.getTotalPopulationOfRegion(emptyResultCon, "Southeast Asia"));
        assertEquals(0, countryReports.getTotalPopulationOfCountry(emptyResultCon, "Myanmar"));
    }
}