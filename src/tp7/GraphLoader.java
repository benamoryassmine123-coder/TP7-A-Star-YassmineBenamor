package tp7;

import java.io.*;
import java.util.*;

/**
 * Classe GraphLoader — charge le graphe depuis un fichier CSV.
 * Extension B du TP7 : séparation données/code.
 *
 * Format CSV attendu (edges.csv) :
 *   source,destination,distance
 *   Tunis,Sousse,140
 *   ...
 *
 * Format CSV heuristique (heuristic.csv) :
 *   ville,h
 *   Tunis,400
 *   ...
 *
 * @author Étudiant GLSI2 — TP7 Fondements de l'IA
 */
public class GraphLoader {

    /**
     * Charge le graphe depuis un fichier CSV.
     */
    public static Graph loadGraph(String edgesFile) throws IOException {
        Graph graph = new Graph();
        BufferedReader br = new BufferedReader(new FileReader(edgesFile));
        String line;
        boolean firstLine = true;

        while ((line = br.readLine()) != null) {
            if (firstLine) { firstLine = false; continue; } // sauter l'en-tête
            String[] parts = line.trim().split(",");
            if (parts.length >= 3) {
                String src    = parts[0].trim();
                String dst    = parts[1].trim();
                double weight = Double.parseDouble(parts[2].trim());
                graph.addEdge(src, dst, weight);
            }
        }
        br.close();
        return graph;
    }

    /**
     * Charge la table heuristique depuis un fichier CSV.
     */
    public static Map<String,Double> loadHeuristic(String heuristicFile) throws IOException {
        Map<String,Double> h = new HashMap<>();
        BufferedReader br = new BufferedReader(new FileReader(heuristicFile));
        String line;
        boolean firstLine = true;

        while ((line = br.readLine()) != null) {
            if (firstLine) { firstLine = false; continue; }
            String[] parts = line.trim().split(",");
            if (parts.length >= 2) {
                h.put(parts[0].trim(), Double.parseDouble(parts[1].trim()));
            }
        }
        br.close();
        return h;
    }
}
