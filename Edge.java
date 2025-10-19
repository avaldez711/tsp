
public class Edge {

    private double weight;
    private final int id = this.hashCode();
    private Node[] nodes;
    private double pheromone = 1;

    public Edge(double weight, Node[] nodes) throws Exception {
        if(nodes != null && nodes.length != 2){
            throw new Exception("nodes array is null or too big");
        }
        if(nodes[0] == nodes[1]){
            throw new Exception("node cannot connect to itself");
        }
        this.nodes = nodes;
        this.weight = weight;
    }

    public double getWeight() {
        return weight;
    }

    public void setWeight(double weight) {
        this.weight = weight;
    }

    public double getPheromone() {
        return pheromone;
    }

    public void setPheromone(double pheromone) {
        this.pheromone = pheromone;
    }

    @Override
    public String toString() {
        return "Edge [weight=" + weight + ", id=" + id + " pheromone= "+ pheromone +"]";
    }
    
    public int contains(Node node){
        int index = -1;
        for(int i = 0; i < nodes.length; i++){
            if(node == nodes[i]){
                index = i;
                break;
            }
        }
        return index;
    }

    public boolean addNode(Node n){
        if(nodes[1] != null){
            return false;
        } else if(nodes[0] == null){
            nodes[0] = n;
            return true;
        } else if(nodes[1] == null){
            nodes[1] = n;
            return true;
        }
        return false;
    }
    public Node getConnectedNode(Node n){
        if(this.contains(n) == -1){
            return null;
        }
        if(nodes[0] == n){
            return nodes[1];
        } else {
            return nodes[0];
        }
    }


}
