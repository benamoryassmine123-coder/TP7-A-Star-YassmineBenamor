package tp7;

import java.util.*;

/**
 * Classe Main — point d'entrée du TP7.
 *
 * Exécute :
 *  1. A* de base : Tunis → Tozeur (graphe original)
 *  2. Q2b : A* avec h(Gafsa) = 500 (heuristique inadmissible)
 *  3. Q3  : Comparaison UCS / Best-First / A*
 *  4. Q4  : Graphe étendu avec Gabès et El Kef
 *
 * @author Étudiant GLSI2 — TP7 Fondements de l'IA
 */
public class Main {

    // ─── Construction du graphe original ────────────────────────────────────
    private static Graph buildOriginalGraph() {
        Graph g = new Graph();
        g.addEdge("Tunis",    "Sousse",   140);
        g.addEdge("Tunis",    "Kairouan", 160);
        g.addEdge("Sousse",   "Kairouan",  90);
        g.addEdge("Sousse",   "Sfax",     130);
        g.addEdge("Kairouan", "Gafsa",    200);
        g.addEdge("Sfax",     "Gafsa",    150);
        g.addEdge("Gafsa",    "Tozeur",    90);
        return g;
    }

    // ─── Heuristique originale ───────────────────────────────────────────────
    private static Map<String,Double> buildOriginalHeuristic() {
        Map<String,Double> h = new HashMap<>();
        h.put("Tunis",    400.0);
        h.put("Sousse",   300.0);
        h.put("Kairouan", 250.0);
        h.put("Sfax",     230.0);
        h.put("Gafsa",    100.0);
        h.put("Tozeur",     0.0);
        return h;
    }

    // ─── Graphe étendu (Q4) ─────────────────────────────────────────────────
    private static Graph buildExtendedGraph() {
        Graph g = buildOriginalGraph();
        g.addEdge("Sfax",   "Gabes",  75);
        g.addEdge("Gabes",  "Gafsa", 130);
        g.addEdge("Tunis",  "ElKef", 170);
        g.addEdge("ElKef",  "Kairouan", 110);
        return g;
    }

    private static Map<String,Double> buildExtendedHeuristic() {
        Map<String,Double> h = buildOriginalHeuristic();
        h.put("Gabes", 180.0);
        h.put("ElKef", 320.0);
        return h;
    }

    // ════════════════════════════════════════════════════════════════════════
    public static void main(String[] args) {

        System.out.println("Nom: Yassmine Ben Amor");
        System.out.println("Groupe: GLSI 2");
    
        // ── 1. A* DE BASE ────────────────────────────────────────────────────
        System.out.println("\n" + "═".repeat(65));
        System.out.println("  PARTIE 1 — A* STANDARD : Tunis → Tozeur");
        System.out.println("═".repeat(65) + "\n");

        Graph              g1 = buildOriginalGraph();
        Map<String,Double> h1 = buildOriginalHeuristic();

        g1.displayGraph();

        AStarAlgorithm astar1 = new AStarAlgorithm(g1, h1);
        List<String>   path1  = astar1.search("Tunis", "Tozeur");
        astar1.printResult(path1);


        // ── 2. Q2b : Heuristique inadmissible h(Gafsa) = 500 ────────────────
        System.out.println("\n\n" + "═".repeat(65));
        System.out.println("  PARTIE 2 — Q2b : h(Gafsa) = 500 (inadmissible)");
        System.out.println("═".repeat(65) + "\n");

        Graph              g2 = buildOriginalGraph();
        Map<String,Double> h2 = buildOriginalHeuristic();
        h2.put("Gafsa", 500.0); // Heuristique inadmissible

        AStarAlgorithm astar2 = new AStarAlgorithm(g2, h2);
        List<String>   path2  = astar2.search("Tunis", "Tozeur");
        astar2.printResult(path2);


        // ── 3. Q3 : Comparaison UCS / Best-First / A* ──────────────────────
        System.out.println("\n\n" + "═".repeat(65));
        System.out.println("  PARTIE 3 — Comparaison : UCS vs Best-First vs A*");
        System.out.println("═".repeat(65) + "\n");

        compareAlgorithms();


        // ── 4. Q4 : Graphe étendu ────────────────────────────────────────────
        System.out.println("\n\n" + "═".repeat(65));
        System.out.println("  PARTIE 4 — Graphe étendu (+ Gabès, El Kef)");
        System.out.println("═".repeat(65) + "\n");

        Graph              g4 = buildExtendedGraph();
        Map<String,Double> h4 = buildExtendedHeuristic();

        g4.displayGraph();

        AStarAlgorithm astar4 = new AStarAlgorithm(g4, h4);
        List<String>   path4  = astar4.search("Tunis", "Tozeur");
        astar4.printResult(path4);


        // ── 5. Chargement depuis CSV (Extension B) ────────────────────────────
        System.out.println("\n\n" + "═".repeat(65));
        System.out.println("  PARTIE 5 — Chargement depuis fichier CSV (Extension B)");
        System.out.println("═".repeat(65) + "\n");

        try {
            Graph              gCSV = GraphLoader.loadGraph("data/edges.csv");
            Map<String,Double> hCSV = GraphLoader.loadHeuristic("data/heuristic.csv");
            AStarAlgorithm     astarCSV = new AStarAlgorithm(gCSV, hCSV);
            List<String>       pathCSV  = astarCSV.search("Tunis", "Tozeur");
            astarCSV.printResult(pathCSV);
        } catch (Exception e) {
            System.out.println("Fichier CSV non trouvé : " + e.getMessage());
        }
    }

    // ─── Méthode de comparaison des 3 algorithmes ───────────────────────────
    private static void compareAlgorithms() {
        Graph              g = buildOriginalGraph();
        Map<String,Double> h = buildOriginalHeuristic();

        String start = "Tunis";
        String goal  = "Tozeur";

        // ── UCS ──
        UCSAlgorithm ucs     = new UCSAlgorithm(g);
        List<String> ucsPath = ucs.search(start, goal);
        double ucsCost       = ucs.getPathCost(ucsPath);

        // ── Best-First ──
        Graph              gBF  = buildOriginalGraph();
        BestFirstSearch    bfs  = new BestFirstSearch(gBF, h);
        List<String>       bfsPath = bfs.search(start, goal);
        double bfsCost          = bfs.getPathCost(bfsPath);

        // ── A* ──
        Graph              gA   = buildOriginalGraph();
        AStarAlgorithm     astar = new AStarAlgorithm(gA, buildOriginalHeuristic());
        List<String>       aPath = astar.search(start, goal);
        double aCost             = gA.getNode(goal).getG();

        // Tableau comparatif
        System.out.println("\n┌──────────────────┬──────────────────────────────────────────┬───────────┬──────────────────┐");
        System.out.println("│ Algorithme       │ Chemin                                   │ Coût (km) │ Nœuds développés │");
        System.out.println("├──────────────────┼──────────────────────────────────────────┼───────────┼──────────────────┤");
        printRow("UCS",        ucsPath, ucsCost,  ucs.getNodesExpanded());
        printRow("Best-First", bfsPath, bfsCost,  bfs.getNodesExpanded());
        printRow("A*",         aPath,   aCost,    astar.getNodesExpanded());
        System.out.println("└──────────────────┴──────────────────────────────────────────┴───────────┴──────────────────┘");
    }

    private static void printRow(String algo, List<String> path, double cost, int nodes) {
        String pathStr = (path != null) ? String.join("→", path) : "null";
        if (pathStr.length() > 40) pathStr = pathStr.substring(0,37) + "...";
        System.out.printf("│ %-16s │ %-40s │ %-9.0f │ %-16d │%n",
                algo, pathStr, cost, nodes);
    }
}
