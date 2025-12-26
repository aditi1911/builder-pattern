package Models;

public class Engine {

    private final double volume;
    private double mileage;
    private boolean started;

    public Engine(double volume, double mileage){
        this.volume=volume;
        this.mileage=mileage;
    }

    public void startEngine(){
        started=true;
    }

    public void stopEngine(){
        started=false;
    }

    public double getVolume() {
        return volume;
    }

    public boolean isStarted() {
        return started;
    }

    public double getMileage() {
        return mileage;
    }

    public void go(){
        if(started){
            this.mileage += mileage;
        }else{
            System.out.println("Please start the car first");
        }
    }
}
