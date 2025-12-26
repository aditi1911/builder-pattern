package Director;

import Builders.Builder;
import Models.*;

public class CarDirector {
    public void makeSUVCar(Builder builder){
        builder.setCarType(CarType.SUV);
        builder.setSeat(2);
        builder.setEngine(new Engine(1.0, 0));
        builder.setTransmission(Transmission.MANUAL);
        builder.setTripComputer(new TripComputer());
        builder.setNavigator(new Navigator());
    }

    public void makeSportsCar(Builder builder){
        builder.setCarType(CarType.SPORTS);
        builder.setSeat(2);
        builder.setEngine(new Engine(3.0, 0));
        builder.setTransmission(Transmission.SEMI_AUTOMATIC);
        builder.setTripComputer(new TripComputer());
        builder.setNavigator(new Navigator());
    }

    public void makeSedanCar(Builder builder){
        builder.setCarType(CarType.SEDAN);
        builder.setSeat(4);
        builder.setEngine(new Engine(2.0, 0));
        builder.setTransmission(Transmission.AUTOMATIC);
    }
}
