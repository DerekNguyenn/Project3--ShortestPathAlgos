package Algorithms;
import java.util.*;

/**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
 *<pre>
 * Class        WeightedGraph.java
 * Description  A class that Extends AbstractGraph to support weighted edges, providing
 *              constructors for building graphs from arrays or lists of
 *              vertices and edges, and offering weighted shortest-path and 
 *              minimum spanning tree (MST) operations.
 * Platform     JDK 24.0.2; Apache NetBeans IDE 27; Windows 10
 * Course       CS 143
 * Hours        4 hours and 45 minutes
 * Date         12/2/2025
 * History Log  
 * @author	<i>Derek Nguyen</i>
 * @version 	%1% %0%
 *</pre>
*~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
public class WeightedGraph<V> extends AbstractGraph<V> 
{
    /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
    <pre>
     * Class       WeightedGraph--default constructor
     * Description Constructs an empty WeightedGraph with no vertices and
     *             no edges, allowing vertices and edges to be added later.
     * Date        12/2/2025
     * History Log 
     * @author     <i>Derek Nguyen</i>
    </pre>
    *~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
    public WeightedGraph() 
    {
    }

    /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
    <pre>
     * Method       WeightedGraph
     * Description  Constructs a WeightedGraph using arrays of vertex objects
     *              and a integer edge matrix.
     * Date         12/2/2025
     * History Log  
     * @author      <i>Derek Nguyen</i>
     * @param       vertices array of vertex objects
     * @param       edges    2D int array where each row represents {u, v, w}
    </pre>
    *~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
    public WeightedGraph(V[] vertices, int[][] edges) 
    {
        createWeightedGraph(java.util.Arrays.asList(vertices), edges);
    }

    /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
    <pre>
     * Method       WeightedGraph
     * Description  Constructs a WeightedGraph using an integer-specified
     *              number of vertices labeled 0..n−1 and an array of weighted
     *              edges, initializing adjacency lists and edge weights.
     * Date         11/25/2025
     * History Log  
     * @author      <i>Derek Nguyen</i>
     * @param       edges             2D int array of weighted edges
     * @param       numberOfVertices  number of vertices in the graph
    </pre>
    *~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
    public WeightedGraph(int[][] edges, int numberOfVertices) 
    {
        List<V> vertices = new ArrayList<>();
        for (int i = 0; i < numberOfVertices; i++)
            vertices.add((V)(Integer.valueOf(i)));

        createWeightedGraph(vertices, edges);
    }

    /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
    <pre>
     * Method       WeightedGraph
     * Description  Constructs a WeightedGraph from lists of vertex objects
     *              and WeightedEdge objects.
     * Date         12/2/2025
     * History Log  
     * @author      <i>Derek Nguyen</i>
     * @param       vertices list of vertex objects
     * @param       edges    list of WeightedEdge objects
    </pre>
    *~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
    public WeightedGraph(List<V> vertices, List<WeightedEdge> edges) 
    {
        createWeightedGraph(vertices, edges);
    }

    /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
    <pre>
     * Method       WeightedGraph
     * Description  Constructs a WeightedGraph labeling vertices numerically
     *              from 0..n−1 and building adjacency lists from a list of
     *              weighted edges.
     * Date         12/2/2025
     * History Log  
     * @author      <i>Derek Nguyen</i>
     * @param       edges             list of WeightedEdge objects
     * @param       numberOfVertices  number of vertices to create
    </pre>
    *~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
    public WeightedGraph(List<WeightedEdge> edges, int numberOfVertices) 
    {
        List<V> vertices = new ArrayList<>();
        for (int i = 0; i < numberOfVertices; i++)
            vertices.add((V)(Integer.valueOf(i)));

        createWeightedGraph(vertices, edges);
    }

    /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
    <pre>
     * Method       createWeightedGraph
     * Description  Initializes the weighted graph by assigning the vertex
     *              list, creating empty adjacency lists, and populating
     *              weighted edges from the provided edge array format {u,v,w}.
     * Date         12/2/2025
     * History Log  
     * @author      <i>Derek Nguyen</i>
     * @param       vertices the list of vertices to store in the graph
     * @param       edges    2D int array where each row contains {u, v, w}
    </pre>
    *~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
    private void createWeightedGraph(List<V> vertices, int[][] edges) 
    {
        this.vertices = vertices;     

        for (int i = 0; i < vertices.size(); i++) 
        {
            neighbors.add(new ArrayList<Edge>()); // Create a list for vertices
        }

        for (int i = 0; i < edges.length; i++) 
        {
            neighbors.get(edges[i][0]).add(
              new WeightedEdge(edges[i][0], edges[i][1], edges[i][2]));
        }
    }

    /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
    <pre>
     * Method       createWeightedGraph
     * Description  Builds the weighted adjacency lists for the graph using
     *              the provided vertex list and a list of WeightedEdge
     *              objects, inserting edges directly into adjacency lists.
     * Date         12/2/2025
     * History Log  
     * @author      <i>Derek Nguyen</i>
     * @param       vertices list of vertices to assign to the graph
     * @param       edges    list of WeightedEdge objects to insert
    </pre>
    *~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
    private void createWeightedGraph(
        List<V> vertices, List<WeightedEdge> edges) 
    {
        this.vertices = vertices;     

        for (int i = 0; i < vertices.size(); i++) 
        {
            neighbors.add(new ArrayList<Edge>()); // Create a list for vertices
        }

        for (WeightedEdge edge: edges) 
        {      
            neighbors.get(edge.u).add(edge); // Add an edge into the list
        }
    }

    /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
    <pre>
     * Method       getWeight
     * Description  Getter method to receieve the weight of the directed edge (u, v) 
     *              by scanning the adjacency list for vertex u.
     * Date         12/2/2025
     * History Log  
     * @author      <i>Derek Nguyen</i>
     * @param       u the starting vertex of the edge
     * @param       v the ending vertex of the edge
     * @return      the weight assigned to edge (u, v)
     * @throws      Exception if the edge does not exist
    </pre>
    *~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
    public double getWeight(int u, int v) throws Exception 
    {
        for (Edge edge : neighbors.get(u)) 
        {
            if (edge.v == v) 
            {
                return ((WeightedEdge)edge).weight;
            }
        }

        throw new Exception("Edge does not exit");
    }

    /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
     *<pre>
     * Method       displayEdges
     * Description  Return the edges with weights as a String.
     * Date         12/2/2025
     * History Log  
     * @author      <i>Derek Nguyen</i>
     * @return      output String
     *</pre>
    *~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/     
    public String displayEdges() 
    {
        StringBuilder output = new StringBuilder();
        for (int u = 0; u < neighbors.size(); u++) 
        {
            output.append(getVertex(u) + ": ");
            for (Edge edge: neighbors.get(u)) 
            {
                output.append(edge.v + "(" + ((WeightedEdge)edge).weight + ") ");
            }
            output.append('\n');
        }
        return output.toString();
    }       
    
    /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
    <pre>
     * Method       printWeightedEdges
     * Description  Prints each weighted edge in the graph to the console by 
     *              iterating through all adjacency lists and displaying each 
     *              edge as (u, v, weight).
     * Date         12/2/2025
     * History Log  
     * @author      <i>Derek Nguyen</i>
    </pre>
    *~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
    public void printWeightedEdges() 
    {
        for (int i = 0; i < getSize(); i++) 
        {
            System.out.print(getVertex(i) + " (" + i + "): ");
            for (Edge edge : neighbors.get(i)) 
            {
                System.out.print("(" + edge.u +
                  ", " + edge.v + ", " + ((WeightedEdge)edge).weight + ") ");
            }
            System.out.println();
        }
    }

    /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
    <pre>
     * Method       addEdge
     * Description  Adds a weighted directed edge to the graph.
     * Date         12/2/2025
     * History Log  
     * @author      <i>Derek Nguyen</i>
     * @param       u      the starting vertex of the edge
     * @param       v      the ending vertex of the edge
     * @param       weight the weight assigned to the edge
     * @return      true if the edge was successfully added; false otherwise
    </pre>
    *~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/ 
    public boolean addEdge(int u, int v, double weight) 
    {
        return addEdge(new WeightedEdge(u, v, weight));
    }

    /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
    <pre>
     * Method       getMinimumSpanningTree
     * Description  Computes and returns an MST of the graph using vertex 0 as
     *              the starting point.
     * Date         12/2/2025
     * History Log  
     * @author      <i>Derek Nguyen</i>
     * @return      an MST instance rooted at vertex 0
    </pre>
    *~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
    public MST getMinimumSpanningTree() 
    {
        return getMinimumSpanningTree(0);
    }

    /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
    <pre>
     * Method       getMinimumSpanningTree
     * Description  Computes a minimum spanning tree (MST) starting from the
     *              given root vertex using a Prim-style greedy algorithm that
     *              iteratively selects the lowest-cost edge to expand the tree.
     * Date         12/2/2025
     * History Log  
     * @author      <i>Derek Nguyen</i>
     * @param       startingVertex the vertex from which MST construction begins
     * @return      an MST object containing parent links and total weight
    </pre>
    *~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
    public MST getMinimumSpanningTree(int startingVertex) 
    {
        // cost[v] stores the cost by adding v to the tree
        double[] cost = new double[getSize()];
        for (int i = 0; i < cost.length; i++) 
        {
            cost[i] = Double.POSITIVE_INFINITY; // Initial cost 
        }
        cost[startingVertex] = 0; // Cost of source is 0

        int[] parent = new int[getSize()]; // Parent of a vertex
        parent[startingVertex] = -1; // startingVertex is the root
        double totalWeight = 0; // Total weight of the tree thus far

        List<Integer> T = new ArrayList<>();

        // Expand T
        while (T.size() < getSize()) 
        {
            // Find smallest cost v in V - T 
            int u = -1; // Vertex to be determined
            double currentMinCost = Double.POSITIVE_INFINITY;
            for (int i = 0; i < getSize(); i++) 
            {
                if (!T.contains(i) && cost[i] < currentMinCost) 
                {
                    currentMinCost = cost[i];
                    u = i;
                }
            }

            T.add(u); // Add a new vertex to T
            totalWeight += cost[u]; // Add cost[u] to the tree

            // Adjust cost[v] for v that is adjacent to u and v in V - T
            for (Edge e : neighbors.get(u)) 
            {
                if (!T.contains(e.v) && cost[e.v] > ((WeightedEdge)e).weight) 
                {
                    cost[e.v] = ((WeightedEdge)e).weight;
                    parent[e.v] = u; 
                }
            }
        } // End of while

        return new MST(startingVertex, parent, T, totalWeight);
    }
    
    /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
    <pre>
     * Method       displayDijkstraAllPairs
     * Description  Computes and formats the all-pairs shortest paths using
     *              Dijkstra’s algorithm.
     * Date         11/30/2025
     * History Log  
     * @author      <i>Derek Nguyen</i>
     * @return      String -- a formatted String containing all Dijkstra paths and costs
    </pre>
    *~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
    public String displayDijkstraAllPairs()
    {
        StringBuffer sb = new StringBuffer();
        int n = getSize();

        sb.append("========== DIJKSTRA ALL-PAIRS ==========\n\n");

        // Run Dijkstra from each source vertex
        for (int src = 0; src < n; src++) 
        {
            // Compute shortest paths tree from src
            ShortestPathTree tree = getShortestPath(src);

            sb.append("From source ").append(getVertex(src)).append(":\n");

            // For each destination (dst) vertex
            for (int dst = 0; dst < n; dst++) 
            {
                if (src == dst) continue; // Skip self-paths

                 // Retrieve path and cost from Dijkstra tree
                List<Integer> path = (List<Integer>) tree.getPath(dst);
                double cost = tree.getCost(dst);

                sb.append("Dijkstra ").append(src)
                  .append(" -> ").append(dst).append(": ")
                  .append(path).append("    Cost = ").append(cost).append("\n");
            }
            sb.append("\n");
        }
        return sb.toString();
    }
    
    /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
    <pre>
     * Method       displayFWAllPairs
     * Description  Runs the Floyd–Warshall algorithm on the weighted graph
     *              and returns a formatted string including the distance
     *              matrix and reconstructed shortest paths for all vertex
     *              pairs.
     * Date         11/30/2025
     * History Log  
     * @author      <i>Derek Nguyen</i>
     * @return      a formatted String containing all FW distances and paths
    </pre>
    *~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
    public String displayFWAllPairs()
    {
        StringBuffer sb = new StringBuffer();
        
        try {
            // Run Floyd–Warshall on the current graph
            FloydWarshall fw = new FloydWarshall(this);
            int n = getSize();
            
            sb.append("========== FLOYD–WARSHALL ALL-PAIRS ==========\n");
            sb.append("Distance matrix:\n");
            
            // Print the FW distance matrix
            for (int i = 0; i < n; i++)
            {
                for (int j = 0; j < n; j++)
                {
                    // Show infinity (∞) for unreachable vertices
                    if (fw.dist[i][j] == Double.POSITIVE_INFINITY)
                        sb.append(String.format("%8s", "∞"));
                    else
                        sb.append(String.format("%8.0f", fw.dist[i][j]));
                }
                sb.append("\n");
            }
            
            sb.append("\nShortest paths (FW):\n");
            
            // Reconstruct paths for all u→v pairs
            for (int u = 0; u < n; u++)
            {
                for (int v = 0; v < n; v++)
                {
                    if (u == v) continue; // Skip self paths
                    
                    // No successor = path does not eist
                    if (fw.next[u][v] == -1)
                    {
                        sb.append("No path from ").append(u).append(" to ")
                                 .append(v).append("\n");
                        continue;
                    }
                    
                    sb.append("FW ").append(u).append(" to ").append(v).append(": ");
                    
                    int current = u;
                    sb.append(current);
                    
                    // Follow successor links to reach v
                    while (current != v)
                    {
                        current = fw.next[current][v];
                        sb.append(" -> ").append(current);
                    }
                    sb.append("\tCost = ").append((int) fw.dist[u][v]).append("\n");
                }
            }
        } 
        catch (Exception ex)
        {
            ex.printStackTrace();
        }
        return sb.toString();
    }
    
    /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
    <pre>
     * Method       displayAStarAllPairs
     * Description  Runs the A* search algorithm on the weighted graph
     *              and returns a formatted string including the distance
     *              matrix and reconstructed shortest paths for all vertex
     *              pairs.
     * Date         11/30/2025
     * History Log  
     * @author      <i>Derek Nguyen</i>
     * @return      a formatted String containing all A* paths and costs
    </pre>
    *~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
    public String displayAStarAllPairs()
    {
        StringBuffer sb = new StringBuffer();
        int n = getSize();
        AStar aStar = new AStar(this);

        sb.append("========== A* ALL-PAIRS ==========\n");

        // For each source vertex
        for (int u = 0; u < n; u++)
        {
            for (int v = 0; v < n; v++)
            {
                try {
                    if (u == v) continue; // Skip self paths
                    
                    // Run A* from u to v
                    List<Integer> path = aStar.findPath(u, v);
                    
                    // Path not found
                    if (path == null || path.isEmpty())
                    {
                        sb.append("A* ").append(u).append(" -> ").append(v)
                                .append(": No path\n");
                        continue;
                    }
                    
                    // Compute total path cost
                    double cost = 0;
                    for (int k = 0; k < path.size() - 1; k++)
                        cost += getWeight(path.get(k), path.get(k + 1));
                    
                    sb.append("A* ").append(u).append(" -> ").append(v)
                            .append(": ").append(path)
                            .append("  Cost = ").append(String.format("%.1f", cost))
                            .append("\n");
                } 
                catch (Exception ex) 
                {
                    ex.printStackTrace();
                }
            }
            sb.append("\n");
        }

        return sb.toString();
    }
    
    /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
    <pre>
     * Class       MST
     * Description Inner class that represents an MST produced by the weighted
     *             graph, storing the total weight of the tree along with the
     *             inherited parent and search-order data from Tree.
     * Date        12/2/2025
     * History Log 
     * @author     <i>Derek Nguyen</i>
    </pre>
    *~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
    public class MST extends Tree 
    {
        private double totalWeight; // Total weight of all edges in the tree

        /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
        <pre>
         * Method       MST -- Default constructor
         * Description  Creates an MST instance by initializing its root,
         *              parent array, traversal order, and total accumulated weight
         *              of all edges included in the spanning tree.
         * Date         12/2/2025
         * History Log  
         * @author      <i>Derek Nguyen</i>
         * @param       root         root vertex of the MST
         * @param       parent       array containing MST parent relationships
         * @param       searchOrder  list of vertices in the order they were added
         * @param       totalWeight  total cost of the minimum spanning tree
        </pre>
        *~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
        public MST(int root, int[] parent, List<Integer> searchOrder,
            double totalWeight) 
        {
            super(root, parent, searchOrder);
            this.totalWeight = totalWeight;
        }

        /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
        <pre>
         * Method       getTotalWeight
         * Description  Returns the total weight of all edges contained in the MST.
         * Date         12/2/2025
         * History Log  
         * @author      <i>Derek Nguyen</i>
         * @return      the sum of weights of all MST edges
        </pre>
        *~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
        public double getTotalWeight() 
        {
            return totalWeight;
        }
    }

    /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
    <pre>
     * Method       getShortestPath
     * Description  Runs Dijkstra’s single-source shortest path algorithm from
     *              the specified source vertex, computing the minimum cost 
     *              paths to all other vertices and returning a ShortestPathTree.
     * Date         11/25/2025
     * History Log  
     * @author      <i>Derek Nguyen</i>
     * @param       sourceVertex the starting vertex for Dijkstra’s algorithm
     * @return      a ShortestPathTree storing all shortest paths from source
    </pre>
    *~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
    public ShortestPathTree getShortestPath(int sourceVertex) 
    {
        // cost[v] stores the cost of the path from v to the source
        double[] cost = new double[getSize()];
        for (int i = 0; i < cost.length; i++) 
        {
            cost[i] = Double.POSITIVE_INFINITY; // Initial cost set to infinity
        }
        cost[sourceVertex] = 0; // Cost of source is 0

        // parent[v] stores the previous vertex of v in the path
        int[] parent = new int[getSize()];
        parent[sourceVertex] = -1; // The parent of source is set to -1

        // T stores the vertices whose path found so far
        List<Integer> T = new ArrayList<>();

        // Expand T
        while (T.size() < getSize()) 
        {
            // Find smallest cost v in V - T 
            int u = -1; // Vertex to be determined
            double currentMinCost = Double.POSITIVE_INFINITY;
            for (int i = 0; i < getSize(); i++) 
            {
                if (!T.contains(i) && cost[i] < currentMinCost) 
                {
                    currentMinCost = cost[i];
                    u = i;
                }
            }

            T.add(u); // Add a new vertex to T

            // Adjust cost[v] for v that is adjacent to u and v in V - T
            for (Edge e : neighbors.get(u)) 
            {
                if (!T.contains(e.v) 
                    && cost[e.v] > cost[u] + ((WeightedEdge)e).weight) 
                {
                    cost[e.v] = cost[u] + ((WeightedEdge)e).weight;
                    parent[e.v] = u; 
                }
            }
        } // End of while

        // Create a ShortestPathTree
        return new ShortestPathTree(sourceVertex, parent, T, cost);
    }

    /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
    <pre>
     * Class       ShortestPathTree
     * Description An inner class that represents the shortest-path results of 
     *             running Dijkstra’s algorithm from a single source vertex, storing 
     *             cost values, parent links, and traversal order for reconstructing paths.
     * Date        11/30/2025
     * History Log 
     * @author     <i>Derek Nguyen</i>
    </pre>
    *~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
    public class ShortestPathTree extends Tree 
    {
        private double[] cost; // cost[v] is the cost from v to source

        /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
        <pre>
         * Method       ShortestPathTree -- default constructor
         * Description  Constructs a ShortestPathTree by initializing the source
         *              vertex, parent array, order of visited vertices, and the 
         *              cost array storing shortest-path distances.
         * Date         11/30/2025
         * History Log  
         * @author      <i>Derek Nguyen</i>
         * @param       source       the root vertex used for Dijkstra’s algorithm
         * @param       parent       array storing each vertex's predecessor
         * @param       searchOrder  order in which vertices were extracted
         * @param       cost         shortest distance from source to each vertex
        </pre>
        *~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
        public ShortestPathTree(int source, int[] parent, 
            List<Integer> searchOrder, double[] cost) 
        {
            super(source, parent, searchOrder);
            this.cost = cost;
        }

        /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
        <pre>
         * Method       getCost
         * Description  Returns the cost of the shortest path from the 
         *              source vertex to the specified destination vertex v.
         * Date         11/30/2025
         * History Log  
         * @author      <i>Derek Nguyen</i>
         * @param       v the vertex whose shortest-path cost is requested
         * @return      the distance from the source to vertex v
        </pre>
        *~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
        public double getCost(int v) 
        {
            return cost[v];
        }

        /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
        <pre>
         * Method       printAllPaths
         * Description  Prints to the console the shortest paths from the source 
         *              vertex to all other vertices, including cost information 
         *              and reconstructed path sequences.
         * Date         11/25/2025
         * History Log  
         * @author      <i>Derek Nguyen</i>
        </pre>
        *~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
        public void printAllPaths() 
        {
            System.out.println("All shortest paths from " +
                vertices.get(getRoot()) + " are:");
            for (int i = 0; i < cost.length; i++) 
            {
                printPath(i); // Print a path from i to the source
                System.out.println("(cost: " + cost[i] + ")"); // Path cost
            }
        }
        
        /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
        <pre>
         * Method       displayAllPaths
         * Description  Returns a formatted string containing all shortest paths 
         *              from the source vertex along with their associated costs.
         * Date         11/30/2025
         * History Log  
         * @author      <i>Derek Nguyen</i>
         * @return      a String representation of all paths and their costs
        </pre>
        *~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
        public String displayAllPaths()
        {
            StringBuilder output = new StringBuilder("\nAll shortest paths from " +
                vertices.get(getRoot()) + " with costs are:\n");
            for (int i = 0; i < cost.length; i++) 
            {
                output.append(displayPath(i));
                //printPath(i); // Print a path from i to the source
                output.append("(cost: " + cost[i] + ")\n"); // Path cost
            }
            return output.toString();
        }
    }
}