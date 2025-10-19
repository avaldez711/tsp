import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Tsp {
    public static void main(String[] args) throws Exception {
       
        // for(int i = 0; i < 100; i++){
        //     List<Node> list = getNodeList(5);
        //     Set<Node> totalNodes = new HashSet<>(list);
        //     Traveler t = new Traveler(new HashSet<>(), totalNodes);
        //     List<Node> route = t.traverse();
        //     System.out.println(list);
        //     System.out.println();
        //     System.out.println(route);
        // }
        List<Node> list = getNodeList(4);
        System.out.println(list);
        Traveler t = new Traveler(new HashSet<>(), new HashSet<>(list));
        Route r = t.antTraversalRouteSimulation(5);
        
        System.out.println();
        System.out.println(r);

    }
    public static List<Node> getNodeList(int size) throws Exception {
        List<Node> nodes = new ArrayList<>();

        for(int i = 0; i < size; i++){
            Node n = new Node();
            nodes.add(n);
            n.setEdges(new HashSet<>());
        }
        for(int i = 0; i < nodes.size(); i++){
            Node n = nodes.get(i);
            for(int k = i+1; k < nodes.size(); k++){
                Node j = nodes.get(k);
                Node[] edgeNodes = {n, j};
                Edge e = new Edge(Math.random() * 20, edgeNodes);
                n.getEdges().add(e);
                j.getEdges().add(e);
            }
        }

        return nodes;
    }
}
