import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Traveler {
    private Set<Node> visited;
    private Set<Node> totalNodes;

    private Node currentNode;

    public List<Node> traverse(){
        List<Node> route = new ArrayList<>();
        if(totalNodes != null && !totalNodes.isEmpty()){
            currentNode = (Node) totalNodes.toArray()[0];
        }
        System.out.println("totalNodes: " + totalNodes);
         double weight = 0;
        while(!isComplete()){
            System.out.println("Visited: " + visited);
            
            System.out.println("currentNode: " + currentNode);
           
            Edge nextEdge = null;
            Set<Edge> possibleEdges = currentNode.getEdges();
            nextEdge = greedyEdge(possibleEdges);
            if(nextEdge == null){
                continue;
            }
            weight += nextEdge.getWeight();
            route.add(currentNode);
            visited.add(currentNode);
            currentNode = nextEdge.getConnectedNode(currentNode);
            System.out.println("next Node: " + currentNode);
        }
        System.out.println("Weight of route: " + weight);
        return route;
    }

    public Route antTraversalRouteSimulation(int traversals){
        List<Route> routes = new ArrayList<>();
        Route route = null;
        for(int i = 0; i< traversals; i++){
            visited.clear();
            currentNode = (Node) totalNodes.toArray()[0];
            //routes.add(antTraverse());
            route = antTraverse();
            
        }
        for(Route r: routes){
            if(route == null){
                route =  r;
                continue;
            } else {
                if(route.getWeight() > r.getWeight()){
                    route = r;
                }
            }
        }
        return route;
    }
    

    private Route antTraverse() {
        double weight = 0;
        List<Node> routeList = new ArrayList<>();
        Route route = null;
        while(!isComplete()){
            Edge selectEdge = selectEdgePheromone(currentNode.getEdges());
            visited.add(currentNode);
            routeList.add(currentNode);
            if(selectEdge != null){
                weight += selectEdge.getWeight(); 
                currentNode = selectEdge.getConnectedNode(currentNode);
            }
           
        }
        route = new Route(weight, routeList);
        updatePheromoneLevels(route);
        return route;
    }

    public Set<Node> getVisited() {
        return visited;
    }




    public void setVisited(Set<Node> visited) {
        this.visited = visited;
    }




    public Set<Node> getTotalNodes() {
        return totalNodes;
    }




    public void setTotalNodes(Set<Node> totalNodes) {
        this.totalNodes = totalNodes;
    }




    public Traveler(Set<Node> visited, Set<Node> totalNodes){
        this.visited = visited;
        this.totalNodes = totalNodes;
    }

    public boolean isComplete() {
        Set<Node> intersection = new HashSet<>(visited);
        intersection.retainAll(totalNodes);
        return intersection.size() == totalNodes.size();
    }

    
    private Edge greedyEdge(Set<Edge> possibleEdges){
        Edge nextEdge = null;
        for(Edge e: possibleEdges){
            Node adjacent = e.getConnectedNode(currentNode);

            if(visited.contains(adjacent)){
                continue;
            } else if( nextEdge == null || e.getWeight() < nextEdge.getWeight()) {
                nextEdge = e;
            }
        }
        if(nextEdge == null){
            for(Edge e: possibleEdges){
                if(!visited.contains(e)){
                    nextEdge = e;
                    break;
                }
            }
        }
        return nextEdge;
    }
//p = (current pheromone level of an edge * 1/weight of edge)/sum(pheromone level of edges* 1/weight of edges)
    private Edge selectEdgePheromone(Set<Edge> edges){
        Edge nextEdge = null;
        double random = Math.random();
        double cumulative = 0;
        List<EdgeProbability> edgeProbabilities = new ArrayList<>();
        List<Edge> possibleEdges = new ArrayList<>();
        for(Edge e: edges){
            if(!visited.contains(e.getConnectedNode(currentNode))){
                possibleEdges.add(e);
            }
        }
        for(Edge e: possibleEdges){
            double probability = e.getPheromone() * (1/e.getWeight()/getDenominator(possibleEdges));
            edgeProbabilities.add(new EdgeProbability(e, probability));
        }
        for(EdgeProbability ep: edgeProbabilities){
            cumulative += ep.getProbability();
            if(random <= cumulative){
                nextEdge = ep.getEdge();
                break;
            }
        }

        return nextEdge;
    }



    private double getDenominator(List<Edge> edges) {
        double denominator = 0;
        for(Edge e: edges){
            denominator += e.getPheromone() * (1/e.getWeight());
        }
        return denominator;
    }
    private class EdgeProbability{
        private Edge edge;
        double probability;
        
        public EdgeProbability(Edge edge, double probability) {
            this.edge = edge;
            this.probability = probability;
        }
        public Edge getEdge() {
            return edge;
        }
        public void setEdge(Edge edge) {
            this.edge = edge;
        }
        public double getProbability() {
            return probability;
        }
        public void setProbability(double probability) {
            this.probability = probability;
        }
        
    }
    private void updatePheromoneLevels(Route route){
        for(int i = 0; i < route.getRoute().size() - 1; i++){
            
            Node start = route.getRoute().get(i);
            Node next = route.getRoute().get(i+1);
            for(Edge e: start.getEdges()){
                if(e.getConnectedNode(start) == next){
                    e.setPheromone(e.getPheromone() + 1/route.getWeight());
                }
            }
        }
    }
}
