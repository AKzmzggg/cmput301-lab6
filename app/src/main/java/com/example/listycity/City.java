package com.example.listycity;

import java.util.Objects;

/**
 * Represents a city with a name and province.
 */
public class City implements Comparable<City> {

    /** City name (e.g., Edmonton). */
    private final String city;

    /** Province/territory name (e.g., Alberta). */
    private final String province;

    /**
     * Creates a City object.
     *
     * @param city city name
     * @param province province/territory name
     */
    public City(String city, String province) {
        this.city = city;
        this.province = province;
    }

    /**
     * Gets the city name.
     *
     * @return city name
     */
    public String getCityName() {
        return city;
    }

    /**
     * Gets the province/territory name.
     *
     * @return province/territory name
     */
    public String getProvinceName() {
        return province;
    }

    /**
     * Compares cities by their city name (lexicographic order).
     *
     * @param other another City
     * @return negative/zero/positive based on name ordering
     */
    @Override
    public int compareTo(City other) {
        return this.city.compareTo(other.getCityName());
    }

    /**
     * Two City objects are considered equal if both city name and province match.
     *
     * @param o other object
     * @return true if equal, otherwise false
     */
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof City)) return false;
        City other = (City) o;
        return Objects.equals(city, other.city) && Objects.equals(province, other.province);
    }

    /**
     * Hash code consistent with equals().
     *
     * @return hash code
     */
    @Override
    public int hashCode() {
        return Objects.hash(city, province);
    }
}