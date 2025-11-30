package Algorithms;

import java.util.Arrays;

/**
 *
 * @author Derek
 */
public class FloydWarshall 
{
    double[][] dist;
    int[][] next;
    int n;
    WeightedGraph g;
    
    public FloydWarshall(WeightedGraph g) throws Exception 
    {
        this.g = g;
        n = g.getSize();
        dist = new double[n][n];
        next = new int[n][n];
        
        // Initialize distance matrix to infinity, except dist[i][i]
        for (int i = 0; i < n; i++) 
        {
            Arrays.fill(dist[i], Double.POSITIVE_INFINITY);
            Arrays.fill(next[i], -1);
            dist[i][i] = 0;
            next[i][i] = i;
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
        for (int k = 0; k < n; k++) 
        {
            for (int i = 0; i < n; i++) 
            {
                if (dist[i][k] == Double.POSITIVE_INFINITY) continue; // Skip INF
                for (int j = 0; j < n; j++) 
                {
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
}
