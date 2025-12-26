package Models;

public class Car {
    private Engine engine;
    private CarType carType;
    private int seats;
    private Transmission transmission;
    private TripComputer tripComputer;
    private Navigator navigator;
    private double fuel =0;

    public Car (CarType carType, Engine engine, int seats, Transmission transmission, TripComputer tripComputer,
         Navigator navigator){
        this.carType = carType;
        this.engine=engine;
        this.seats = seats;
        this.transmission = transmission;
        this.tripComputer = tripComputer;
        if(this.tripComputer != null){
            tripComputer.setCar(this);
        }
        this.navigator = navigator;
    }

    public Engine getEngine() {
        return engine;
    }

    public CarType getCarType() {
        return carType;
    }

    public int getSeats() {
        return seats;
    }

    public Transmission getTransmission() {
        return transmission;
    }

    public TripComputer getTripComputer() {
        return tripComputer;
    }

    public Navigator getNavigator() {
        return navigator;
    }

    public double getFuel() {
        return fuel;
    }
}
