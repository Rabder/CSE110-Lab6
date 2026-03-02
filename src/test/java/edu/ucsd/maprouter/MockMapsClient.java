package edu.ucsd.maprouter;

public class MockMapsClient implements IMapsClient{

    double fixedTime;

    MockMapsClient(double fixedTime) {
        this.fixedTime = fixedTime;
    }

    @Override
    public double getMinutesEstimate(String start, String end) {
        return this.fixedTime;
    }
    
    public void setMinutes(double fixedTime) {
        this.fixedTime = fixedTime;
    }
}
