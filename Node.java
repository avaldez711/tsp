import java.util.Set;

public class Node {
    private Set<Edge> edges;
    private final int id = this.hashCode();
    

    public Node(Set<Edge> edges) {
        this.edges = edges;
    }
    public Node() {
    }



    public Set<Edge> getEdges(){
        return this.edges;
    }
    public void setEdges(Set<Edge> edges){
        this.edges = edges;
    }
    @Override
    public String toString() {
        // return "Node: " + id;
        return "Node [id=" + id + " edges=" + edges + "]";
    }
}
