package tp7;

import java.util.*;

/**
 * Classe BestFirstSearch — Recherche Meilleur d'Abord.
 * Sélectionne le nœud de plus faible h(n) (heuristique seule).
 * Non optimal mais généralement plus rapide que UCS.
 *
 * @author Étudiant GLSI2 — TP7 Fondements de l'IA
 */
public class BestFirstSearch {

    private Graph              graph;
    private Map<String,Double> heuristic;
    private int                nodesExpanded;

    public BestFirstSearch(Graph graph, Map<String,Double> heuristic) {
        this.graph        = graph;
        this.heuristic    = heuristic;
        this.nodesExpanded = 0;
    }

    public List<String> search(String startId, String goalId) {
        nodesExpanded = 0;

        for (Node n : graph.getAllNodes()) {
            n.setG(Double.MAX_VALUE);
            n.setParent(null);
        }

        // PriorityQueue ordonnée par h(n)
        PriorityQueue<Node> openList = new PriorityQueue<>(
                Comparator.comparingDouble(n -> heuristic.getOrDefault(n.getId(), 0.0)));
        Set<String> visited = new HashSet<>();

        Node start = graph.getNode(startId);
        start.setG(0);
        openList.add(start);
        visited.add(startId);

        while (!openList.isEmpty()) {
            Node current = openList.poll();

            if (current.getId().equals(goalId)) {
                return reconstructPath(current);
            }

            nodesExpanded++;

            for (Edge edge : graph.getNeighbors(current.getId())) {
                Node neighbor = edge.getDestination();
                if (!visited.contains(neighbor.getId())) {
                    visited.add(neighbor.getId());
                    neighbor.setG(current.getG() + edge.getWeight());
                    neighbor.setParent(current);
                    openList.add(neighbor);
                }
            }
        }
        return null;
    }

    private List<String> reconstructPath(Node goal) {
        List<String> path = new ArrayList<>();
        Node cur = goal;
        while (cur != null) { path.add(0, cur.getId()); cur = cur.getParent(); }
        return path;
    }

    public int getNodesExpanded() { return nodesExpanded; }

    public double getPathCost(List<String> path) {
        if (path == null || path.isEmpty()) return -1;
        Node goal = graph.getNode(path.get(path.size()-1));
        return goal.getG();
    }
}
