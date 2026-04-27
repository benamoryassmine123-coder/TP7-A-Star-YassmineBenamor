package tp7;

import java.util.*;

/**
 * Classe Graph — représente le graphe routier tunisien.
 * Utilise une liste d'adjacence pour stocker les arêtes.
 * Le graphe est NON ORIENTÉ (toutes les routes sont bidirectionnelles).
 *
 * @author Étudiant GLSI2 — TP7 Fondements de l'IA
 */
public class Graph {

    // Table associant chaque ville à ses arêtes adjacentes
    private Map<String, Node>       nodes;
    private Map<String, List<Edge>> adjacencyList;

    public Graph() {
        this.nodes         = new HashMap<>();
        this.adjacencyList = new HashMap<>();
    }

    /**
     * Ajoute un nœud (ville) au graphe.
     * @param id Identifiant de la ville
     */
    public void addNode(String id) {
        if (!nodes.containsKey(id)) {
            nodes.put(id, new Node(id));
            adjacencyList.put(id, new ArrayList<>());
        }
    }

    /**
     * Ajoute une arête bidirectionnelle entre deux villes.
     * @param sourceId      Ville source
     * @param destId        Ville destination
     * @param weight        Distance en km
     */
    public void addEdge(String sourceId, String destId, double weight) {
        addNode(sourceId);
        addNode(destId);

        Node source = nodes.get(sourceId);
        Node dest   = nodes.get(destId);

        // Arête A → B
        adjacencyList.get(sourceId).add(new Edge(source, dest, weight));
        // Arête B → A (graphe non orienté)
        adjacencyList.get(destId).add(new Edge(dest, source, weight));
    }

    /**
     * Retourne le nœud correspondant à une ville.
     */
    public Node getNode(String id) {
        return nodes.get(id);
    }

    /**
     * Retourne la liste des arêtes adjacentes à un nœud.
     */
    public List<Edge> getNeighbors(String id) {
        return adjacencyList.getOrDefault(id, new ArrayList<>());
    }

    /**
     * Retourne tous les nœuds du graphe.
     */
    public Collection<Node> getAllNodes() {
        return nodes.values();
    }

    /**
     * Affiche le graphe (liste d'adjacence).
     */
    public void displayGraph() {
        System.out.println("=== Graphe Routier Tunisien ===");
        for (Map.Entry<String, List<Edge>> entry : adjacencyList.entrySet()) {
            System.out.print(entry.getKey() + " -> ");
            for (Edge e : entry.getValue()) {
                System.out.print(e.getDestination().getId() + "(" + e.getWeight() + "km) ");
            }
            System.out.println();
        }
        System.out.println();
    }
}
