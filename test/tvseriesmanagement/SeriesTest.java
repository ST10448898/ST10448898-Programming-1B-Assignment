/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit4TestClass.java to edit this template
 */
package tvseriesmanagement;

import java.util.Scanner;
import org.junit.After;
import org.junit.AfterClass;
import org.junit.Before;
import org.junit.BeforeClass;
import org.junit.Test;
import static org.junit.Assert.*;

/**
 *
 * @author lab_services_student
 */

public class SeriesTest {
    private Series series;

    @BeforeClass
    public static void setUpClass() {
        // Runs once before all tests
    }

    @AfterClass
    public static void tearDownClass() {
        // Runs once after all tests
    }

    @Before
    public void setUp() {
        series = new Series();
        // Clear list for each test using reflection
        try {
            java.lang.reflect.Field field = Series.class.getDeclaredField("seriesList");
            field.setAccessible(true);
            ((java.util.ArrayList<SeriesModel>) field.get(null)).clear();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @After
    public void tearDown() {
        // Runs after each test
    }

    @Test
    public void testSearchSeries() {
        SeriesModel model = new SeriesModel();
        model.seriesId = "101";
        model.seriesName = "Extreme Sports";
        model.seriesAge = "12";
        model.seriesNumberOfEpisodes = "10";

        addToList(model);

        String result = series.searchSeries("101");
        String expected = "*************************\n" +
                          "SERIES ID: 101\n" +
                          "SERIES NAME: Extreme Sports\n" +
                          "SERIES AGE RESTRICTION: 12\n" +
                          "SERIES NUMBER OF EPISODES: 10\n" +
                          "*************************";
        assertEquals(expected, result);
    }

    @Test
    public void testSearchSeries_SeriesNotFound() {
        String result = series.searchSeries("999");
        assertEquals("Series with Series Id: 999 was not found!\n*************************", result);
    }

    @Test
    public void testUpdateSeries() {
        SeriesModel model = new SeriesModel();
        model.seriesId = "101";
        model.seriesName = "Old Name";
        model.seriesAge = "12";
        model.seriesNumberOfEpisodes = "10";
        addToList(model);

        // Mock scanner input
        String input = "New Name\n10\n12\n";
        Scanner scanner = new Scanner(input);
        series.updateSeries("101", scanner);

        String searchResult = series.searchSeries("101");
        assertTrue(searchResult.contains("New Name"));
        assertTrue(searchResult.contains("10")); // age
        assertTrue(searchResult.contains("12")); // episodes
    }

    @Test
    public void testDeleteSeries() {
        SeriesModel model = new SeriesModel();
        model.seriesId = "101";
        addToList(model);

        String input = "y\n";
        Scanner scanner = new Scanner(input);
        boolean deleted = series.deleteSeries("101", scanner);
        assertTrue(deleted);

        String result = series.searchSeries("101");
        assertTrue(result.contains("not found"));
    }

    @Test
    public void testDeleteSeries_SeriesNotFound() {
        String input = "y\n";
        Scanner scanner = new Scanner(input);
        boolean deleted = series.deleteSeries("999", scanner);
        assertFalse(deleted);
    }

    @Test
    public void testSeriesAgeRestriction_AgeValid() {
        assertTrue(series.isValidAge("10"));
        assertTrue(series.isValidAge("2"));
        assertTrue(series.isValidAge("18"));
    }

    @Test
    public void testSeriesAgeRestriction_SeriesAgeInValid() {
        assertFalse(series.isValidAge("1"));
        assertFalse(series.isValidAge("19"));
        assertFalse(series.isValidAge("Ten"));
        assertFalse(series.isValidAge(""));
    }

    private void addToList(SeriesModel model) {
        try {
            java.lang.reflect.Field field = Series.class.getDeclaredField("seriesList");
            field.setAccessible(true);
            ((java.util.ArrayList<SeriesModel>) field.get(null)).add(model);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}