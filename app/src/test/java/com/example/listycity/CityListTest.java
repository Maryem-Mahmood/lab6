package com.example.listycity;

// Step 1: Correct JUnit 5 Imports (Delete the Media3 import!)
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import java.util.List;

/**
 * This is the complete test class for CityList
 */
public class CityListTest {


    private CityList mockCityList() {
        CityList cityList = new CityList();
        cityList.add(mockCity());
        return cityList;
    }

    private City mockCity() {
        return new City("Edmonton", "Alberta");
    }

    @Test
    void testAdd() {
        CityList cityList = mockCityList();
        assertEquals(1, cityList.getCities().size());

        City city = new City("Regina", "Saskatchewan");
        cityList.add(city);

        assertEquals(2, cityList.getCities().size());
        assertTrue(cityList.getCities().contains(city));
    }

    @Test
    void testAddException() {
        CityList cityList = mockCityList();
        City city = new City("Edmonton", "Alberta");

        assertThrows(IllegalArgumentException.class, () -> {
            cityList.add(city);
        });
    }

    // Step 24 & 28: Test for getCities() sorting behavior
    @Test
    void testGetCities() {
        CityList cityList = mockCityList(); // Contains Edmonton (E)

        // Let's add Charlottetown (C). Since C comes before E, it should move to position 0.
        City city = new City("Charlottetown", "Prince Edward Island");
        cityList.add(city);

        // Check if Charlottetown (C) is now at index 0
        assertEquals(0, city.compareTo(cityList.getCities().get(0)));

        // Check if Edmonton (E) is now at index 1
        assertEquals(0, mockCity().compareTo(cityList.getCities().get(1)));
    }
    @Test
    void testHasCity() {
        CityList cityList = new CityList();
        City city = mockCity();
        assertFalse(cityList.hasCity(city)); // Should be false initially
        cityList.add(city);
        assertTrue(cityList.hasCity(city));  // Should be true after adding
    }

    @Test
    void testDelete() {
        CityList cityList = mockCityList();
        City city = new City("Regina", "Saskatchewan");
        cityList.add(city);

        assertEquals(2, cityList.countCities());
        cityList.delete(city);
        assertEquals(1, cityList.countCities());
        assertFalse(cityList.hasCity(city));
    }

    @Test
    void testDeleteException() {
        CityList cityList = mockCityList();
        City city = new City("Yellowknife", "NT");

        // Verifies exception is thrown if we try to delete a city not in the list
        assertThrows(IllegalArgumentException.class, () -> {
            cityList.delete(city);
        });
    }

    @Test
    void testCountCities() {
        CityList cityList = new CityList();
        assertEquals(0, cityList.countCities());
        cityList.add(mockCity());
        assertEquals(1, cityList.countCities());
    }
}