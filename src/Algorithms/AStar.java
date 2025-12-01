package Algorithms;

import Algorithms.AbstractGraph.Edge;
import java.util.Arrays;
import java.util.Comparator;
import java.util.LinkedList;
import java.util.List;
import java.util.PriorityQueue;

/**
 *
 * @author Derek
 */
public class AStar 
{
    WeightedGraph g;
    
    public AStar(WeightedGraph g) 
    {
        this.g = g;
    }
    
    double h (int u, int goal) 
    {
        return Math.abs(u - goal);
    }
    
    List<Integer> findPath(int start, int goal) throws Exception 
    {
        int n = g.getSize();
        double[] gCost = new double[n];
        double[] fCost = new double[n];
        int[] parent = new int[n];
        
        Arrays.fill(gCost, Double.POSITIVE_INFINITY);
        Arrays.fill(fCost, Double.POSITIVE_INFINITY);
        Arrays.fill(parent, -1);
        
        gCost[start] = 0;
        fCost[start] = h(start, goal);
        
        PriorityQueue<Integer> open = new PriorityQueue<>(Comparator.comparingDouble(i -> fCost[i]));
        open.add(start);
        
        while (!open.isEmpty()) 
        {
            int u = open.poll(); // Node with the lowest fCost
            
            if (u == goal) break;
            
            for (Edge e : (List<Edge>) g.neighbors.get(u)) 
            {
                int v = e.v;
                double w = ((WeightedEdge)e).weight;
                
                double tentativeG = gCost[u] + w;
                
                if (tentativeG < gCost[v]) 
                {
                    gCost[v] = tentativeG;
                    fCost[v] = tentativeG + h(v, goal);
                    parent[v] = u;
                    open.add(v);
                }
            }
        }
        
        LinkedList<Integer> path = new LinkedList<>();
            for (int current = goal; current != -1; current = parent[current])
                path.addFirst(current);
        return path;
    }
    
    double pathCost(List<Integer> path) throws Exception 
    {
        double c = 0;
        for (int i = 0; i < path.size() - 1; i++)
            c += g.getWeight(path.get(i), path.get(i + 1));
        return c;
    }
}
