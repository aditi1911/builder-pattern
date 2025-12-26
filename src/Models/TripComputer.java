package Models;

public class TripComputer {

    private Car car;

    public void setCar(Car car){
        this.car=car;
    }

    public void showFuelLevel(){
        System.out.println("Fuel Level: "+car.getFuel());
    }

    public void showStatus(){
        if(this.car.getEngine().isStarted()){
            System.out.println("Car is ready to move!!");
        }else{
            System.out.println("Engine is off");
        }
    }
}
