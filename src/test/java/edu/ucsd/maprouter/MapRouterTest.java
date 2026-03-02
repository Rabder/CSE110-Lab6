package edu.ucsd.maprouter;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

/**
 * Unit test for simple App.
 */
public class MapRouterTest {
    /**
     * Test for calculateTravelTime method in MapRouter class.
     */

    // checks if calculateTravelTime is 12.5 minutes, but method returns random numbers
    // test will pass fail randomly
    @Test
    void testCalculateTravelTime() {

        MockMapsClient mockMap = new MockMapsClient(12.5);

        MapRouter router = new MapRouter(mockMap);

        double result = router.calculateTravelTime("UCSD", "Airport");

        assertEquals(12.5, result, "The travel time should be 12.5");
    }

    /**
     * Test for calculateTravelTime method in MapRouter class with different travel
     * times.
     */
    @Test
    void testDifferentTravelTime() {

        MockMapsClient mockMap = new MockMapsClient(12.5);

        MapRouter router = new MapRouter(mockMap);

        double result = router.calculateTravelTime("UCSD", "Airport");

        assertEquals(12.5, result, "The travel time should be 12.5");

        mockMap.setMinutes(20);

        result = router.calculateTravelTime("UCSD", "Airport");

        assertEquals(20, result, "The travel time should be 20");
    }
}
