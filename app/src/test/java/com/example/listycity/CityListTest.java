package com.example.listycity;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CityListTest {

    private CityList cityList;
    private City edmonton;

    @BeforeEach
    void setUp() {
        cityList = new CityList();
        edmonton = new City("Edmonton", "Alberta");
        cityList.add(edmonton);
    }

    @Test
    void testHasCity_true() {
        assertTrue(cityList.hasCity(new City("Edmonton", "Alberta")));
    }

    @Test
    void testHasCity_false() {
        assertFalse(cityList.hasCity(new City("Calgary", "Alberta")));
    }

    @Test
    void testCountCities() {
        assertEquals(1, cityList.countCities());
        cityList.add(new City("Regina", "Saskatchewan"));
        assertEquals(2, cityList.countCities());
    }

    @Test
    void testDelete_existingCity() {
        assertEquals(1, cityList.countCities());
        cityList.delete(new City("Edmonton", "Alberta"));
        assertEquals(0, cityList.countCities());
        assertFalse(cityList.hasCity(new City("Edmonton", "Alberta")));
    }

    @Test
    void testDelete_notFound_throws() {
        assertThrows(IllegalArgumentException.class, () -> {
            cityList.delete(new City("Vancouver", "British Columbia"));
        });
    }

    @Test
    void testAdd_duplicate_throws() {
        assertThrows(IllegalArgumentException.class, () -> {
            cityList.add(new City("Edmonton", "Alberta"));
        });
    }
}
