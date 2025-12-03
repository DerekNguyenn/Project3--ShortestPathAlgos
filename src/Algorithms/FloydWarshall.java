package Algorithms;

import java.util.Arrays;

/**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
<pre>
 * Class       FloydWarshall
 * Description Implements the Floyd–Warshall algorithm for computing 
 *             all-pairs shortest paths in a weighted graph.
 * Platform     JDK 24.0.2; Apache NetBeans IDE 27; Windows 10
 * Course       CS 143
 * Hours        3 hours and 45 minutes
 * Date        11/30/2025
 * History Log 
 * @author     <i>Derek Nguyen</i>
</pre>
*~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
public class FloydWarshall 
{
    double[][] dist;    // Distance matrix
    int[][] next;       // Successor matrix
    int n;              // Number of vertices in the graph
    WeightedGraph g;    // Reference to weighted graph
    
    /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
    <pre>
     * Constructor  FloydWarshall
     * Description  Constructs a FloydWarshall object by initializing the 
     *              distance matrix, successor matrix, loading direct edge 
     *              weights, and performing the triple-nested loop to compute 
     *              all-pairs shortest paths.
     * Date         11/30/2025
     * History Log  
     * @author      <i>Derek Nguyen</i>
     * @param       g the weighted graph on which the algorithm will run
     * @throws      Exception if the graph contains invalid data or weights
    </pre>
    *~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
    public FloydWarshall(WeightedGraph g) throws Exception 
    {
        this.g = g;
        n = g.getSize();
        dist = new double[n][n];
        next = new int[n][n];
        
        // Initialize distance matrix to infinity, except dist[i][i]
        for (int i = 0; i < n; i++) 
        {
            // Set all distances to infinity initially
            Arrays.fill(dist[i], Double.POSITIVE_INFINITY);
            Arrays.fill(next[i], -1); // All successors are unknown (-1)
            dist[i][i] = 0; // Distance from any vertex to itself
            next[i][i] = i; // Successor of a vertex to itself is itself
        }
        
        // Initialize path matrix
        for (int u = 0; u < n; u++) 
        {
            for (Object vObj : g.getNeighbors(u)) 
            {
                int v = (Integer)vObj;
                dist[u][v] = g.getWeight(u, v);
                next[u][v] = v;
            }
        }
        
        // Triple loop to update distance and path
        // Tries improving every i→j path using intermediate node k
        for (int k = 0; k < n; k++) 
        {
            for (int i = 0; i < n; i++) 
            {
                // Skip if i to k is unreachable
                if (dist[i][k] == Double.POSITIVE_INFINITY) continue; // Skip INF
                for (int j = 0; j < n; j++) 
                {
                    // If path i to k to j is shorter, update dist and next
                    if (dist[k][j] == Double.POSITIVE_INFINITY) continue; // Skip INF
                    if (dist[i][k] + dist[k][j] < dist[i][j]) 
                    {
                        dist[i][j] = dist[i][k] + dist[k][j];
                        next[i][j] = next[i][k];
                    }
                }
            }
        }
    }
    
    /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
    <pre>
     * Method       printPath
     * Description  Prints the shortest path from vertex u to vertex v using 
     *              the successor matrix, displaying each intermediate vertex 
     *              in order and the total  path cost.
     * Date         11/30/2025
     * History Log  
     * @author      <i>Derek Nguyen</i>
     * @param       u the starting vertex
     * @param       v the destination vertex
    </pre>
    *~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
    public void printPath(int u, int v) 
    {
        // If successor is -1, no path exists
        if(next[u][v] == -1) 
        {
            System.out.println("No path from " + u + " to " + v);
            return;
        }
        
        System.out.print("FW " + u + " -> " + v + ": ");
        
        // Construct path by repeatedly advancing successors
        int current = u;
        System.out.print(current);
        
        // Follow successors until reaching destination v
        while (current != v) 
        {
            current = next[current][v];
            System.out.print(" -> " + current);
        }

        System.out.println("\tCost = " + (int) dist[u][v]);
    }
    
    /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
    <pre>
     * Method       printMatrix
     * Description  Prints the final distance matrix produced by the 
     *              Floyd–Warshall algorithm, using ∞ to denote unreachable 
     *              vertex pairs and zero or finite distances otherwise.
     * Date         11/30/2025
     * History Log  
     * @author      <i>Derek Nguyen</i>
    </pre>
    *~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
    public void printMatrix() 
    {
        System.out.println("Distance matrix:");
        
        for (int i = 0; i < n; i++) 
        {
            for (int j = 0; j < n; j++) 
            {
                if (dist[i][j] == Double.POSITIVE_INFINITY)
                    System.out.printf("%8s", "∞");
                else
                    System.out.printf("%8.0f", dist[i][j]);
            }
            System.out.println();
        }
    }
}
