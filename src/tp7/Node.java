package tp7;

/**
 * Classe Node — représente un nœud dans le graphe de recherche A*.
 *
 * Contrainte de conception : h(n) N'EST PAS stocké en dur dans la classe Node.
 * Il est injecté depuis une source externe (table HashMap dans AStarAlgorithm).
 * Cela respecte le principe de séparation des responsabilités : la structure du
 * graphe (Node/Edge/Graph) ne connaît pas l'heuristique — c'est l'algorithme qui
 * l'injecte au moment du calcul. Ainsi, on peut changer d'heuristique sans
 * modifier la structure de données.
 *
 * @author Étudiant GLSI2 — TP7 Fondements de l'IA
 */
public class Node implements Comparable<Node> {

    private String id;       // Identifiant de la ville (ex: "Tunis")
    private double g;        // Coût réel depuis la source
    private double h;        // Heuristique (injectée depuis l'extérieur)
    private double f;        // f(n) = g(n) + h(n)
    private Node parent;     // Référence au nœud parent (pour reconstruction du chemin)

    /**
     * Constructeur principal
     * @param id Nom de la ville
     */
    public Node(String id) {
        this.id = id;
        this.g = Double.MAX_VALUE; // Initialement infini
        this.h = 0;
        this.f = Double.MAX_VALUE;
        this.parent = null;
    }

    /**
     * Met à jour les valeurs g, h, f et le parent.
     * h est injectée ici depuis l'extérieur (table heuristique).
     */
    public void update(double g, double h, Node parent) {
        this.g = g;
        this.h = h;
        this.f = g + h;
        this.parent = parent;
    }

    // Getters
    public String getId()     { return id; }
    public double getG()      { return g; }
    public double getH()      { return h; }
    public double getF()      { return f; }
    public Node   getParent() { return parent; }

    // Setters
    public void setG(double g)         { this.g = g; }
    public void setH(double h)         { this.h = h; }
    public void setF(double f)         { this.f = f; }
    public void setParent(Node parent) { this.parent = parent; }

    /**
     * Comparaison basée sur f(n) pour la PriorityQueue.
     */
    @Override
    public int compareTo(Node other) {
        return Double.compare(this.f, other.f);
    }

    @Override
    public String toString() {
        return id + "(f=" + (int)f + ")";
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Node)) return false;
        Node other = (Node) obj;
        return this.id.equals(other.id);
    }

    @Override
    public int hashCode() {
        return id.hashCode();
    }
}
