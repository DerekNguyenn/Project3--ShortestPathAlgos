package Algorithms;

import java.io.*;
import java.util.*;

/**
 *
 * @author Derek
 */
public class AllPairsShortestPaths 
{
    public static void main(String[] args) throws Exception 
    {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter edges file: ");
        String filePath = "./src/Data/" + sc.nextLine().trim();
        
        // Load edges and build graph
        int[][] edges = loadEdges(filePath);
        int n = getVertexCount(edges);
        WeightedGraph graph = new WeightedGraph<>(edges, n);
        
        System.out.println("\nGraph has " + n + " vertices.\n");
        printAdjList(graph);
        
        // Floyd-Warshall All-Pairs
        System.out.println("\n========== FLOYD-WARSHALL ALL-PAIRS ==========");
        FloydWarshall fw = new FloydWarshall(graph);
        fw.printMatrix();
        
        // Djikstra All-Pairs
        System.out.println("\n========== DIKJSTRA ALL-PAIRS ==========");
        for (int s = 0; s < n; s++) 
        {
            System.out.println("\nAll shortest paths from " + s + " with costs are:");
            WeightedGraph<Integer>.ShortestPathTree tree = graph.getShortestPath(s);
            
            for (int v = 0; v < n; v++) 
            {
                List<Integer> path = tree.getPath(v);
                System.out.print("A path from " + s + " to " + v + ": ");
                
                for (int x : path) 
                    System.out.print(x + " ");
                
                System.out.println("(cost: " + tree.getCost(v) + ")");
            }
        }
        
        // A* All-Pairs
        System.out.println("\n========== DIKJSTRA ALL-PAIRS ==========");
        AStar astar = new AStar(graph);
        
        for (int s = 0; s < n; s++) 
        {
            System.out.println("\nAll shortest paths from " + s + " with costs are:");
            
            for (int v = 0; v < n; v++) 
            {
                List<Integer> path;
                double cost;
                
                try 
                {
                    path = astar.findPath(s, v);
                    
                    if (s != v && path.size() == 1) 
                    {
                        System.out.println("A path from " + s + " to " + v + ": No path exists.");
                        continue;
                    }
                    
                    cost = astar.pathCost(path);
                }
                catch (Exception ex) 
                {
                    System.out.println("A path from " + s + " to " + v + " Error computing path.");
                    continue;
                }
                
                // Print the path
                System.out.print("A path from " + s + " to " + v + ": ");
                for (int x : path)
                    System.out.print(x + " ");

                System.out.println(" (cost: " + cost + ")");
            }
        }
    }

    private static int[][] loadEdges(String edgesFile) throws Exception
    {
        List<int[]> list = new ArrayList<>();
        
        try 
        {
            File file = new File(edgesFile);
            Scanner inFile = new Scanner(file);
            
            String line = inFile.nextLine();
            int numberOfVertices = Integer.parseInt(line);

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
        
        return list.toArray(new int[list.size()][]);
    }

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
    
    private static void printAdjList(WeightedGraph<Integer> graph) 
    {
        System.out.println("Adjaceny List:");
        
        for (int u = 0; u < graph.getSize(); u++) 
        {
            System.out.print("(" + u + "): ");
            for (AbstractGraph.Edge edge : graph.neighbors.get(u)) 
            {
                System.out.print("(" + edge.u + ", " + edge.v + "," +
                        ((WeightedEdge)edge).weight + ") ");                
            }
            System.out.println();
        }
    }
}
