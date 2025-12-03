package Algorithms;

import Algorithms.AbstractGraph.Edge;
import java.util.Arrays;
import java.util.Comparator;
import java.util.LinkedList;
import java.util.List;
import java.util.PriorityQueue;

/**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
 *<pre>
 * Class        AStar.java
 * Description  A class that implements the A* Search Algorithm for computing 
 *              the shortest path between two vertices in an undirected, weighted graph.
 *              In this implementation, the heuristic is |u - goal|. 
 *              The algorithm includes:
 *                  gCost[v] — known cost from start to v
 *                  fCost[v] — gCost[v] + h(v), used for priority ordering
 *                  parent[v] — predecessor for reconstructing shortest path
 *              A priority queue (min-heap) expands vertices in order of 
 *              increasing fCost until the goal is reached or no path exists.
 * Platform     JDK 24.0.2; Apache NetBeans IDE 27; Windows 10
 * Course       CS 143
 * Hours        4 hours and 30 minutes
 * Date         12/2/2025
 * History Log  
 * @author	<i>Derek Nguyen</i>
 * @version 	%1% %0%
 * @see     	Algorithms.WeightedGraph
 * @see         java.util.PriorityQueue
 *</pre>
*~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
public class AStar 
{
    WeightedGraph g;
    
     /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
     * Constructor  AStar
     * Description  Create an AStar instance by associating it with the 
     *              specified WeightedGraph, enabling shortest-path computation 
     *              using the A* search algorithm on the provided graph structure.
     *
     * Date         11/30/2025
     * History Log
     * @author      <i>Derek Nguyen</i>
     * @param       g weighted graph
     * @see         Algorithms.WeightedGraph
     *~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
    public AStar(WeightedGraph g) 
    {
        this.g = g;
    }
    
    /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
     *<pre>
     * Method       h()
     * Description  Computes the heuristic estimate for the A* algorithm by 
     *              returning the absolute difference between the current vertex 
     *              index and the goal index, an admissible and consistent 
     *              heuristic for index-based graphs that ensures optimal path 
     *              finding.
     * @author      <i>Derek Nguyen</i>
     * Date         12/1/2025
     * History Log  
     * @param       u current vertex index
     * @param       goal target vertex index
     * @return      the heuristic estimate |u - goal|
     * @see         Algorithms.AStar
    *</pre>
    *~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
    double h (int u, int goal) 
    {
        return Math.abs(u - goal);
    }
    
    /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
     *<pre>
     * Method       findPath()
     * Description  Uses the A* search algorithm to compute the shortest path 
     *              between the specified start and goal vertices in the weighted graph. 
     *              The method maintains gCost (distance from start), fCost (gCost + heuristic), 
     *              and parent references for path reconstruction. A min-priority queue 
     *              expands the next vertex with the smallest estimated total cost using 
     *              the heuristic h(u, goal) = |u − goal|. Throws an Exception 
     *              if invalid graph access occurs.
     * @author      <i>Derek Nguyen</i>
     * Date         12/1/2025
     * History Log  
     * @param start the starting vertex index
     * @param goal the goal vertex index
     * @return a List of integers representing the reconstructed path from start 
     *         to goal.
     * @see WeightedGraph
     * @see java.util.PriorityQueue
    *</pre>
    *~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
    List<Integer> findPath(int start, int goal) throws Exception 
    {
        int n = g.getSize();
        double[] gCost = new double[n]; // cost from start to each vertex; g(n)
        double[] fCost = new double[n]; // total cost
        int[] parent = new int[n];
        
        // Initialiez cost and parents
        Arrays.fill(gCost, Double.POSITIVE_INFINITY);
        Arrays.fill(fCost, Double.POSITIVE_INFINITY);
        Arrays.fill(parent, -1);
        
        gCost[start] = 0;
        fCost[start] = h(start, goal);
        
        // Ordered by lowest fCost value
        PriorityQueue<Integer> open = new PriorityQueue<>(Comparator.comparingDouble(i -> fCost[i]));
        open.add(start);
        
        while (!open.isEmpty()) 
        {
            int u = open.poll(); // Node with the lowest fCost
            
            if (u == goal) break;
            
            // Traverse all neighbors of u
            for (Edge e : (List<Edge>) g.neighbors.get(u)) 
            {
                int v = e.v;
                double w = ((WeightedEdge)e).weight;
                
                double tentativeG = gCost[u] + w; // Tentative new path cost
                
                // Use new shorter path if found
                if (tentativeG < gCost[v]) 
                {
                    gCost[v] = tentativeG;
                    fCost[v] = tentativeG + h(v, goal);
                    parent[v] = u;
                    open.add(v);
                }
            }
        }
        
        // Reconstruct final path list
        LinkedList<Integer> path = new LinkedList<>();
            for (int current = goal; current != -1; current = parent[current])
                path.addFirst(current);
        return path;
    }
    
     /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
     * Method       pathCost
     * Description  Computes the total cost of a given path. The total cost is
     *              the sum of all consecutive edges along the path.
     * Date         11/30/2025
     * History Log  
     * @author      <i>Derek Nguyen</i>
     * @param       path a list of vertex indices representing a connected path
     * @return      double -- total weight
     * @throws      Exception if an edge between two consecutive vertices does 
     *              not exist or graph weight retrieval fails
     * @see         Algorithms.WeightedGraph
     *~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
    double pathCost(List<Integer> path) throws Exception 
    {
        double c = 0;
        for (int i = 0; i < path.size() - 1; i++)
            c += g.getWeight(path.get(i), path.get(i + 1));
        return c;
    }
}
