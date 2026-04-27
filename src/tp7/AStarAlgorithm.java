package tp7;

import java.util.*;

/**
 * Classe AStarAlgorithm — implémentation complète de l'algorithme A*.
 *
 * L'heuristique h(n) est injectée via une Map externe, conformément à la
 * contrainte de conception : la classe Node ne stocke pas h(n) en dur.
 *
 * L'algorithme utilise :
 *  - Open list  : PriorityQueue ordonnée par f(n) croissant
 *  - Closed list : HashSet des nœuds définitivement explorés
 *
 * @author Étudiant GLSI2 — TP7 Fondements de l'IA
 */
public class AStarAlgorithm {

    private Graph              graph;
    private Map<String,Double> heuristic;   // h(n) injectée depuis l'extérieur
    private int                nodesExpanded; // Nombre de nœuds développés

    /**
     * @param graph     Le graphe routier
     * @param heuristic Table heuristique ville → h(n)
     */
    public AStarAlgorithm(Graph graph, Map<String,Double> heuristic) {
        this.graph        = graph;
        this.heuristic    = heuristic;
        this.nodesExpanded = 0;
    }

    /**
     * Exécute A* depuis startId jusqu'à goalId.
     * @return Liste des nœuds formant le chemin optimal, ou null si aucun chemin.
     */
    public List<String> search(String startId, String goalId) {
        nodesExpanded = 0;

        // Réinitialiser tous les nœuds du graphe
        for (Node n : graph.getAllNodes()) {
            n.setG(Double.MAX_VALUE);
            n.setH(0);
            n.setF(Double.MAX_VALUE);
            n.setParent(null);
        }

        // Open list : PriorityQueue ordonnée par f(n)
        PriorityQueue<Node> openList   = new PriorityQueue<>();
        // Closed list : ensemble des nœuds explorés
        Set<String>         closedList = new HashSet<>();
        // Pour retrouver rapidement les nœuds dans l'open list
        Map<String,Node>    openMap    = new HashMap<>();

        // Initialiser le nœud de départ
        Node startNode = graph.getNode(startId);
        double hStart  = heuristic.getOrDefault(startId, 0.0);
        startNode.update(0, hStart, null);

        openList.add(startNode);
        openMap.put(startId, startNode);

        int iteration = 0;

        System.out.println("╔══════════════════════════════════════════════════════════════╗");
        System.out.println("║          ALGORITHME A* — Tunis → " + goalId + "              ║");
        System.out.println("╚══════════════════════════════════════════════════════════════╝\n");

        while (!openList.isEmpty()) {
            iteration++;

            // Extraire le nœud de plus faible f(n)
            Node current = openList.poll();
            openMap.remove(current.getId());

            // Affichage de la trace (Tâche 3)
            printIteration(iteration, current, openList, closedList);

            // Si on a atteint la destination
            if (current.getId().equals(goalId)) {
                System.out.println("\n✅ Destination atteinte : " + goalId);
                return reconstructPath(current);
            }

            // Ajouter à la closed list
            closedList.add(current.getId());
            nodesExpanded++;

            // Développer les voisins
            for (Edge edge : graph.getNeighbors(current.getId())) {
                Node neighbor = edge.getDestination();
                String neighborId = neighbor.getId();

                // Ignorer les nœuds déjà explorés
                if (closedList.contains(neighborId)) continue;

                double gNew = current.getG() + edge.getWeight();
                double hNew = heuristic.getOrDefault(neighborId, 0.0);

                // Si le voisin n'est pas dans l'open list ou si on trouve un meilleur chemin
                if (!openMap.containsKey(neighborId) || gNew < neighbor.getG()) {
                    neighbor.update(gNew, hNew, current);

                    if (openMap.containsKey(neighborId)) {
                        // Retirer l'ancienne version (PriorityQueue ne supporte pas update)
                        openList.remove(neighbor);
                    }
                    openList.add(neighbor);
                    openMap.put(neighborId, neighbor);
                }
            }
        }

        System.out.println("\n❌ Aucun chemin trouvé entre " + startId + " et " + goalId);
        return null;
    }

    /**
     * Reconstruit le chemin depuis le nœud destination en remontant les parents.
     */
    private List<String> reconstructPath(Node goalNode) {
        List<String> path = new ArrayList<>();
        Node current = goalNode;
        while (current != null) {
            path.add(0, current.getId());
            current = current.getParent();
        }
        return path;
    }

    /**
     * Affiche la trace d'une itération (Tâche 3).
     */
    private void printIteration(int iter, Node current,
                                 PriorityQueue<Node> openList, Set<String> closedList) {
        System.out.println("=== Itération " + iter + " ===");
        System.out.printf("Nœud courant : %-12s | g=%-6.0f h=%-6.0f f=%.0f%n",
                current.getId(), current.getG(), current.getH(), current.getF());

        // Open list
        List<Node> openSorted = new ArrayList<>(openList);
        Collections.sort(openSorted);
        System.out.print("Open list  : [");
        for (int i = 0; i < openSorted.size(); i++) {
            Node n = openSorted.get(i);
            System.out.printf("%s(f=%.0f)", n.getId(), n.getF());
            if (i < openSorted.size()-1) System.out.print(", ");
        }
        System.out.println("]");

        // Closed list
        System.out.println("Closed list: " + closedList);
        System.out.println();
    }

    /**
     * Affiche le résultat final (Tâche 4).
     */
    public void printResult(List<String> path) {
        if (path == null) {
            System.out.println("Aucun chemin trouvé.");
            return;
        }

        System.out.println("\n╔══════════════════════════════════════════════════════════╗");
        System.out.println("║                  RÉSULTAT FINAL A*                      ║");
        System.out.println("╚══════════════════════════════════════════════════════════╝");

        // Chemin optimal
        System.out.print("Chemin optimal : ");
        System.out.println(String.join(" → ", path));

        // Coût total
        Node goalNode = graph.getNode(path.get(path.size()-1));
        System.out.printf("Coût total     : %.0f km%n", goalNode.getG());

        // Nombre de nœuds développés
        System.out.println("Nœuds développés : " + nodesExpanded);
    }

    public int getNodesExpanded() { return nodesExpanded; }
}
