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
        String file = sc.nextLine().trim();
        
        // Load edges and build graph
        int[][] edges = loadEdges(file);
        int n = getVertexCount(edges);
        WeightedGraph graph = new WeightedGraph<>(edges, n);
        
        System.out.println("\nGraph loaded with " + n + " vertices.\n");
//        printAdjList(graph);
        
        System.out.println("\n========== FLOYD–WARSHALL ALL-PAIRS ==========");
        FloydWarshall fw = new FloydWarshall(graph);
//        fw.printMatrix();
        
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
}
