package tp7;

/**
 * Classe Edge — représente une arête pondérée dans le graphe routier.
 * Chaque arête connecte deux villes avec un coût (distance en km).
 *
 * @author Étudiant GLSI2 — TP7 Fondements de l'IA
 */
public class Edge {

    private Node source;       // Nœud source (ville de départ)
    private Node destination;  // Nœud destination (ville d'arrivée)
    private double weight;     // Poids de l'arête (distance en km)

    /**
     * Constructeur
     * @param source      Nœud source
     * @param destination Nœud destination
     * @param weight      Distance en km
     */
    public Edge(Node source, Node destination, double weight) {
        this.source = source;
        this.destination = destination;
        this.weight = weight;
    }

    public Node getSource()      { return source; }
    public Node getDestination() { return destination; }
    public double getWeight()    { return weight; }

    @Override
    public String toString() {
        return source.getId() + " --[" + weight + " km]--> " + destination.getId();
    }
}
