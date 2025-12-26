package Builders;

import Models.*;

public class CarBuilder implements Builder{
    private CarType carType;
    private Engine engine;
    private int seats;
    private Transmission transmission;
    private TripComputer tripComputer;
    private Navigator navigator;


    @Override
    public void setCarType(CarType carType) {
        this.carType = carType;
    }

    @Override
    public void setSeat(int seats) {
        this.seats= seats;
    }

    @Override
    public void setEngine(Engine engine) {
        this.engine = engine;
    }

    @Override
    public void setTransmission(Transmission transmission) {
        this.transmission = transmission;
    }

    @Override
    public void setTripComputer(TripComputer tripComputer) {
        this.tripComputer = tripComputer;
    }

    @Override
    public void setNavigator(Navigator navigator) {
        this.navigator=navigator;
    }

    public Car getCar(){
        return new Car(carType,engine, seats, transmission, tripComputer,navigator);
    }
}
