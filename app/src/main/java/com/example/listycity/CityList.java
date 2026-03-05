package com.example.listycity;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * This is a class that keeps track of a list of city objects
 */
public class CityList {
    // Step 6: Private list to hold the city objects
    private List<City> cities = new ArrayList<>();

    /**
     * Step 7: This adds a city to the list if the city does not exist.
     * If the city already exists, it throws an IllegalArgumentException.
     * @param city
     *      This is a candidate city to add
     */
    public void add(City city) {
        if (cities.contains(city)) {
            throw new IllegalArgumentException();
        }
        cities.add(city);
    }

    /**
     * Step 8 & 12: This returns a list of city objects sorted according to the city name.
     * It uses Collections.sort which relies on the compareTo method in the City class.
     * @return
     *      Return the sorted list
     */
    public List<City> getCities() {
        List<City> list = cities;
        Collections.sort(list);
        return list;
    }
    /**
     * Checks if a city exists in the list
     * @param city The city to check
     * @return True if exists, False otherwise
     */
    public boolean hasCity(City city) {
        return cities.contains(city);
    }

    /**
     * Removes a city from the list if it exists
     * @param city The city to remove
     * @throws IllegalArgumentException if city is not in the list
     */
    public void delete(City city) {
        if (!cities.contains(city)) {
            throw new IllegalArgumentException("City not found in the list");
        }
        cities.remove(city);
    }

    /**
     * Returns the total number of cities in the list
     * @return The count of cities
     */
    public int countCities() {
        return cities.size();
    }
}