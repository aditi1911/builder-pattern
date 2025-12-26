package Builders;

import Models.*;

public interface Builder {
    void setCarType(CarType carType);
    void setSeat(int seats);
    void setEngine(Engine engine);
    void setTransmission(Transmission transmission);
    void setTripComputer(TripComputer tripComputer);
    void setNavigator(Navigator navigator);
}
