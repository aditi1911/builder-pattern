package Models;

public class Navigator {
    private String route;

    public Navigator(){
        route = "B-520, SMR Vinay Symphony, Hyderabad";
    }

    public Navigator(String route){
        this.route = route;
    }

    public String getRoute() {
        return route;
    }
}
