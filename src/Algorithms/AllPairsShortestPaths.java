package Algorithms;

import java.io.*;
import java.util.*;

/**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
<pre>
 * Class       AllPairsShortestPaths
 * Description Console-based testing program for loading a weighted graph 
 *             from an edges file, displaying its adjacency list, and 
 *             running all-pairs shortest path algorithms including 
 *             Floyd–Warshall, Dijkstra, and A*, printing results to 
 *             the console.
 * Platform     JDK 24.0.2; Apache NetBeans IDE 27; Windows 10
 * Course       CS 143
 * Hours        3 hours and 45 minutes
 * Date         11/30/2025
 * History Log 
 * @author     <i>Derek Nguyen</i>
 * @version 	%1% %0%
</pre>
*~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
public class AllPairsShortestPaths 
{
    /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
    <pre>
     * Method       main
     * Description  Entry point for the console application that loads an 
     *              edges file, constructs a weighted graph, prints its 
     *              adjacency list, and executes Floyd–Warshall, Dijkstra, 
     *              and A* all-pairs shortest path outputs.
     * Date         11/30/2025
     * History Log  
     * @param       args command-line arguments (not used)
     * @throws      Exception if graph loading or algorithm execution fails
    </pre>
    *~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
    public static void main(String[] args) throws Exception 
    {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter edges file: ");
        String filePath = "./src/Data/" + sc.nextLine().trim();
        
        // Load edges and build graph
        int[][] edges = loadEdges(filePath);
        int n = getVertexCount(edges);
        WeightedGraph graph = new WeightedGraph<>(edges, n);
        
        System.out.println("\nGraph loaded with " + n + " vertices.\n");
        printAdjList(graph);
        
        // Floyd-Warshall All-Pairs
        System.out.println("\n========== FLOYD-WARSHALL ALL-PAIRS ==========");
        FloydWarshall fw = new FloydWarshall(graph);
        fw.printMatrix(); // Display FW distance matrixx
        
        System.out.println("\nShortest paths (FW):");
        for (int u = 0; u < n; u++) 
        {
            for (int v = 0; v < n; v++) 
            {
                if (u == v) continue;   // Skip self-paths
                fw.printPath(u, v);     // Print FW path from u to v
            }
        }
        
        // Djikstra All-Pairs
        System.out.println("\n========== DIKJSTRA ALL-PAIRS ==========");
        for (int s = 0; s < n; s++) 
        {
            System.out.println("\nFrom source " + s + ": ");
            WeightedGraph<Integer>.ShortestPathTree tree = graph.getShortestPath(s);
            
            for (int v = 0; v < n; v++) 
            {
                if (s == v) continue;   // Skip self-paths
                
                System.out.print("Dijkstra " + s + " -> " + v + ": ");                
                tree.printPath(v);
                System.out.println(" Cost = " + tree.getCost(v));
            }
        }
        
        // A* All-Pairs
        System.out.println("\n========== DIKJSTRA ALL-PAIRS ==========");
        AStar astar = new AStar(graph);
        
        for (int s = 0; s < n; s++) 
        {
            System.out.println("\nFrom source " + s + ":");
            
            for (int v = 0; v < n; v++) 
            {
                if (s == v) continue;   // Skip self-paths
                
                List<Integer> path;
                double cost;
                
                try 
                {
                    // Find and validate path
                    path = astar.findPath(s, v);
                    
                    if (s != v && path.size() == 1) 
                    {
                        System.out.println("A* A path from " + s + " to " + v + "does not exist.");
                        continue;
                    }
                    
                    cost = astar.pathCost(path); // Total cost
                }
                catch (Exception ex) 
                {
                    System.out.println("A* " + s + " -> " + v + ": Error computing path.");
                    continue;
                }
                
                // Print the path
                System.out.print("A* " + s + " -> " + v + ": Path = ");
                System.out.print(path);

                System.out.println(" Cost = " + cost);
            }
        }
    }

    /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
    <pre>
     * Method       loadEdges
     * Description  Reads an edges file, extracts all vertex pairs and weights, 
     *              and builds a bidirectional edge list suitable for graph 
     *              construction; returns edges in {u, v, w} format.
     * Date         11/30/2025
     * History Log  
     * @param       edgesFile the path to the weighted edges file
     * @return      a 2D array containing all parsed edges
     * @throws      Exception if file format is invalid or unreadable
    </pre>
    *~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
    private static int[][] loadEdges(String edgesFile) throws Exception
    {
        List<int[]> list = new ArrayList<>();
        
        try 
        {
            File file = new File(edgesFile);
            Scanner inFile = new Scanner(file);
            
            // First line = number of vertices
            String line = inFile.nextLine();
            int numberOfVertices = Integer.parseInt(line);

            // Read remaining lines containing edges
            while (inFile.hasNext()) 
            {
                line = inFile.nextLine().trim();
                if (line.isEmpty()) continue;

                String[] tokens = line.split("[\\|+]"); // Split by '|'

                for (String t : tokens) 
                {
                    t = t.trim();
                    if (t.isEmpty()) continue;

                    String[] commaTokens = t.split("[\\,+]"); // Split line at ,
                    int u = Integer.parseInt(commaTokens[0].trim());
                    int v = Integer.parseInt(commaTokens[1].trim());
                    double w = Double.parseDouble(commaTokens[2].trim());

                    list.add(new int[]{u, v, (int) w});
                    list.add(new int[]{v, u, (int) w});
                }
            }
            
            inFile.close();
        }
        catch (FileNotFoundException fnexp) 
        {
            System.out.println("File not found.");
        }
        
        // List<int[]> to int[][]
        return list.toArray(new int[list.size()][]);
    }

    /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
    <pre>
     * Method       getVertexCount
     * Description  Determines the number of vertices in the graph.
     * Date         11/30/2025
     * History Log  
     * @param       edges the 2D edge array in {u, v, w} format
     * @return      int -- the number of vertices
    </pre>
    *~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
    private static int getVertexCount(int[][] edges) 
    {
        int max = -1;
        
        for (int[] e : edges) 
        {
            if (e[0] > max)
                max = e[0];
            if (e[1] > max)
                max = e[1];
        }
        
        return max + 1;
    }
    
    /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
    <pre>
     * Method       printAdjList
     * Description  Prints the adjacency list of the given weighted graph to 
     *              the console, including vertex indices and edge weights.
     * Date         11/25/2025
     * History Log  
     * @param       graph the WeightedGraph whose adjacency list is displayed
    </pre>
    *~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
    private static void printAdjList(WeightedGraph<Integer> graph) 
    {
        System.out.println("Adjaceny List:");
        
        for (int u = 0; u < graph.getSize(); u++) 
        {
            System.out.print("(" + u + "): ");
            
            // Print each outgoing edge for vertex u
            for (AbstractGraph.Edge edge : graph.neighbors.get(u)) 
            {
                System.out.print("(" + edge.u + ", " + edge.v + ", " +
                        ((WeightedEdge)edge).weight + ") ");                
            }
            System.out.println();
        }
    }
}
