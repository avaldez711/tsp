import java.util.List;

public class Route {
    private double weight;
    private List<Node> route;
    
    public Route(double weight, List<Node> route) {
        this.weight = weight;
        this.route = route;
    }
    
    public double getWeight() {
        return weight;
    }
    public void setWeight(double weight) {
        this.weight = weight;
    }
    public List<Node> getRoute() {
        return route;
    }
    public void setRoute(List<Node> route) {
        this.route = route;
    }
    @Override
    public String toString() {
        return "Route [weight=" + weight + ", route=" + route + "]";
    }
}
