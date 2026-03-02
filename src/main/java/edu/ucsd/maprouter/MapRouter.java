package edu.ucsd.maprouter;

public class MapRouter {    
    /**
     * Calculates travel time between two points.
     */

    IMapsClient client;
    MapRouter(IMapsClient client) {
        this.client = client;
    }

    // tightly coupled GoogleMapsClient inside MapRouter
    // cant swap in fake client for testing 
    public double calculateTravelTime(String start, String end) {
        
        double time = this.client.getMinutesEstimate(start, end);

        System.out.println("Route found: " + time + " minutes.");
        return time;
    }
}