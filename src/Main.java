import Builders.CarBuilder;
import Director.CarDirector;
import Models.Car;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        CarBuilder builder = new CarBuilder();
        CarDirector director = new CarDirector();

        director.makeSedanCar(builder);
        Car car = builder.getCar();
        System.out.println("Cartype: "+ car.getCarType());
    }
}