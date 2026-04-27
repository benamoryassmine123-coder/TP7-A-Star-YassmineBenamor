package tp7;

import java.util.*;

/**
 * Classe UCSAlgorithm — Uniform Cost Search (Recherche à Coût Uniforme).
 * Sélectionne le nœud de plus faible g(n) (coût réel).
 * N'utilise PAS d'heuristique → aveugle à la destination.
 *
 * @author Étudiant GLSI2 — TP7 Fondements de l'IA
 */
public class UCSAlgorithm {

    private Graph graph;
    private int   nodesExpanded;

    public UCSAlgorithm(Graph graph) {
        this.graph        = graph;
        this.nodesExpanded = 0;
    }

    public List<String> search(String startId, String goalId) {
        nodesExpanded = 0;

        // Réinitialiser
        for (Node n : graph.getAllNodes()) {
            n.setG(Double.MAX_VALUE);
            n.setParent(null);
        }

        // PriorityQueue ordonnée par g(n)
        PriorityQueue<Node> openList = new PriorityQueue<>(Comparator.comparingDouble(Node::getG));
        Set<String>         closed   = new HashSet<>();
        Map<String,Node>    openMap  = new HashMap<>();

        Node start = graph.getNode(startId);
        start.setG(0);
        start.setF(0);
        openList.add(start);
        openMap.put(startId, start);

        while (!openList.isEmpty()) {
            Node current = openList.poll();
            openMap.remove(current.getId());

            if (current.getId().equals(goalId)) {
                return reconstructPath(current);
            }

            closed.add(current.getId());
            nodesExpanded++;

            for (Edge edge : graph.getNeighbors(current.getId())) {
                Node neighbor = edge.getDestination();
                if (closed.contains(neighbor.getId())) continue;

                double gNew = current.getG() + edge.getWeight();
                if (gNew < neighbor.getG()) {
                    neighbor.setG(gNew);
                    neighbor.setF(gNew);
                    neighbor.setParent(current);

                    if (openMap.containsKey(neighbor.getId())) {
                        openList.remove(neighbor);
                    }
                    openList.add(neighbor);
                    openMap.put(neighbor.getId(), neighbor);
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
