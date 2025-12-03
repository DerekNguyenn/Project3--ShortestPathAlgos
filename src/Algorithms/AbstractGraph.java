package Algorithms;

import java.util.*;

/**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
*<pre>
 * Interface    AbstractGraph.java
 * Description  Crucial abstract class in the triad of defining data structures
 *              in Java with interfaces, abstract classes and concrete classes.
 *              The AbstractGraph overrides the Graph abstract methods and 
 *              provides a number of other methods to be used by the 
 *              UnweightedGraph and WeightedGraph classes
 * Platform     JDK 24.0.2; Apache NetBeans IDE 27; Windows 10
 * Course       CS 143
 * Hours        2 hours and 4 minutes
 * Date         11/25/2025
 * History Log  
 * @author	<i>Derek Nguyen</i>
 * @version 	%1% %0%
 * @param       <V> generic type
 *</pre>
 *~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
public abstract class AbstractGraph<V> implements Graph<V> 
{
    protected List<V> vertices = new ArrayList<>(); // Store vertices
    protected List<List<Edge>> neighbors = new ArrayList<>(); // Adjacency lists

     /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
     * Constructor  AbstractGraph--Default constructor
     * Description  Protected no-argument constructor used to create an empty 
     *              graph instance.
     * Date         11/20/2025
     * History Log  
     * @author      <i>Derek Nguyen</i>
     * @see         Algorithms.AbstractGraph
     *~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
    protected AbstractGraph() 
    {
    }

    /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
    * Constructor  AbstractGraph--Overloaded constructor
    * Description  Constructs an AbstractGraph using an array of vertices and an 
    *              array of edges. Initializes the vertex list and 
    *              adjacency structure.
    * Date         11/20/2025
    * History Log  
    * @author      <i>Derek Nguyen</i>
    * @param       vertices  array of vertex objects
    * @param       edges     2D array where each row represents an edge 
    *                        formatted as {u, v} or {u, v, w}
    * @see         Algorithms.AbstractGraph
    *~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
    protected AbstractGraph(V[] vertices, int[][] edges) 
    {
        for (int i = 0; i < vertices.length; i++)
            addVertex(vertices[i]);

        createAdjacencyLists(edges, vertices.length);
    }

    /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
    * Method       AbstractGraph--Overloaded constructor
    * Description  Constructs an AbstractGraph using a list of vertices and a 
    *              list of edges.
    * Date         11/20/2025
    * History Log
    * @author      <i>Derek Nguyen</i>
    * @param       vertices a list of vertices
    * @param       edges a list of Edge objects (connections between vertices)
    * @see         Algorithms.AbstractGraph
    * @see         Algorithms.AbstractGraph#createAdjacencyLists
    *~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
    protected AbstractGraph(List<V> vertices, List<Edge> edges) 
    {
        for (int i = 0; i < vertices.size(); i++)
            addVertex(vertices.get(i));

        createAdjacencyLists(edges, vertices.size());
    }

    /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
    * Method       AbstractGraph
    * Description  Constructs an AbstractGraph for integer vertices 0, 1, 2, and
    *              edge list.
    * Date         11/20/2025
    * History Log  
    * @author       <i>Derek Nguyen</i>
    * @param       edges a list of Edge objects
    * @param       numberOfVertices total number of vertices
    * @see         Algorithms.AbstractGraph
    * @see         Algorithms.AbstractGraph#createAdjacencyLists
    *~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
    protected AbstractGraph(List<Edge> edges, int numberOfVertices) 
    {
        for (int i = 0; i < numberOfVertices; i++) 
            addVertex((V)(Integer.valueOf(i))); // vertices is {0, 1, ...}

        createAdjacencyLists(edges, numberOfVertices);
    }

    /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
    * Method       AbstractGraph
    * Description  Construct a graph from integer vertices 0, 1, and edge array.
    * Date         11/25/2025
    * History Log  
    *
    * @author      <i>Derek Nguyen</i>
    * @param       edges a 2D array representing an edge {u, v} or {u, v, w}
    * @param       numberOfVertices total number of vertices
    * @see         Algorithms.AbstractGraph
    * @see         Algorithms.AbstractGraph#createAdjacencyLists
    *~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
    protected AbstractGraph(int[][] edges, int numberOfVertices) 
    {
        for (int i = 0; i < numberOfVertices; i++) 
            addVertex((V)(Integer.valueOf(i))); // vertices is {0, 1, ...}

        createAdjacencyLists(edges, numberOfVertices);
    }

    /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
    * Method       createAdjacencyLists
    * Description  Create adjacency lists for each vertex.
    * Date         11/25/2025
    * History Log  
    * @author      <i>Derek Nguyen</i>
    * @param       edges a 2D array representing an edge {u, v} or {u, v, w}
    * @param       numberOfVertices total number of vertices
    * @see         Algorithms.AbstractGraph#addEdge
    *~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
    private void createAdjacencyLists(int[][] edges, int numberOfVertices) 
    {
        for (int i = 0; i < edges.length; i++) 
        {
            addEdge(edges[i][0], edges[i][1]);
        }
    }

    /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
    * Method       createAdjacencyLists
    * Description  Create adjacency lists for each vertex
    * Date         11/25/2025
    * History Log  
    * @author      <i>Derek Nguyen</i>
    * @param       edges a 2D array representing an edge {u, v} or {u, v, w}
    * @param       numberOfVertices total number of vertices
    * @see         Algorithms.AbstractGraph#addEdge
    *~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
    private void createAdjacencyLists(List<Edge> edges, int numberOfVertices) 
    {
        for (Edge edge: edges) 
        {
            addEdge(edge.u, edge.v);
        }
    }

    /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
    * Method       getSize
    * Description  Overridden method to return the number of vertices in the graph.
    * Date         11/25/2025
    * History Log  
    * @author      <i>Derek Nguyen</i>
    * @return      int -- the number of vertices in the graph
    * @see         Algorithms.AbstractGraph
    *~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
    @Override
    public int getSize() 
    {
      return vertices.size();
    }

    /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
    * Method       getVertices
    * Description  Return the vertices in the graph as a list.
    * Date         11/25/2025
    * History Log  
    * @author      <i>Derek Nguyen</i>
    * @return      List -- a List containing all vertices in the graph
    * @see         Algorithms.AbstractGraph
    *~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
    @Override
    public List<V> getVertices() 
    {
      return vertices;
    }

    /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
    * Method       getVertex
    * Description  Return the vertex object for the specified vertex
    * Date         11/25/2025
    * History Log  
    * @author      <i>Derek Nguyen</i>
    * @param       index index of the vertex
    * @return      int -- the vertex object at the specified index
    * @see         Algorithms.AbstractGraph
    *~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
    @Override
    public V getVertex(int index) 
    {
        return vertices.get(index);
    }

    /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
    * Method       getIndex
    * Description  Return the index for the specified vertex object.
    * Date         11/25/2025
    * History Log  
    * @author      <i>Derek Nguyen</i>
    * @param       v the vertex object
    * @return      int -- index of the vertex, or -1 if not found
    * @see         Algorithms.AbstractGraph
    *~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/    
    @Override
    public int getIndex(V v) 
    {
        return vertices.indexOf(v);
    }

    /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
    * Method       getNeighbors
    * Description  Return the neighbors of the specified vertex.
    * Date         11/25/2025
    * History Log  
    * @author      <i>Derek Nguyen</i>
    * @param       index index of the vertex
    * @return      List -- A list of integers representing neighbor vertices
    * @see         Algorithms.AbstractGraph
    *~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/ 
    @Override
    public List<Integer> getNeighbors(int index) 
    {
        List<Integer> result = new ArrayList<>();
        for (Edge e: neighbors.get(index))
            result.add(e.v);

        return result;
    }

    /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
    * Method       getDegree
    * Description  Return the degree for a specified vertex.
    * Date         11/25/2025
    * History Log  
    * @author      <i>Derek Nguyen</i>
    * @param       index index of the vertex
    * @return      int -- number of outgoing edges for the vertex
    * @see         Algorithms.AbstractGraph
    *~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/ 
    @Override
    public int getDegree(int v) 
    {
        return neighbors.get(v).size();
    }

    /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
    * Method       printEdges
    * Description  Print the edges of a graph in (u,v ) format.
    * Date         11/25/2025
    * History Log  
    * @author      <i>Derek Nguyen</i>
    *~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/ 
    @Override
    public void printEdges() 
    {
        for (int u = 0; u < neighbors.size(); u++) 
        {
            System.out.print(getVertex(u) + " (" + u + "): ");
            for (Edge e: neighbors.get(u)) 
            {
                System.out.print("(" + getVertex(e.u) + ", " +
                    getVertex(e.v) + ") ");
            }
            System.out.println();
        }
    }

    /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
    * Method       clear
    * Description  Clear graph
    * Date         11/25/2025
    * History Log  
    * @author      <i>Derek Nguyen</i>
    *~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
    @Override
    public void clear() 
    {
        vertices.clear();
        neighbors.clear();
    }

    /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
    * Method       addVertex
    * Description  Add a vertex to the graph.
    * Date         11/25/2025
    * History Log  
    * @author      <i>Derek Nguyen</i>
    * @param       vertex vertex object to be added
    * @return      boolean -- true if the vertex was successfully added; false if it 
    *              already exists in the graph
    * @see         Algorithms.AbstractGraph
    *~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
    @Override 
    public boolean addVertex(V vertex) 
    {
        if (!vertices.contains(vertex)) 
        {
            vertices.add(vertex);
            neighbors.add(new ArrayList<Edge>());
            return true;
        }
        else 
        {
            return false;
        }
    }

    /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
    * Method       addEdge
    * Description  Adds the specified edge to the graph.
    * Date         11/25/2025
    * History Log  
    * @author      <i>Derek Nguyen</i>
    * @param       e the Edge object
    * @return      boolean -- true if the edge was added; false if it already exists
    * @throws      IllegalArgumentException if either endpoint index is invalid
    * @see         Algorithms.AbstractGraph
    *~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/ 
    protected boolean addEdge(Edge e) 
    {
        if (e.u < 0 || e.u > getSize() - 1)
            throw new IllegalArgumentException("No such index: " + e.u);

        if (e.v < 0 || e.v > getSize() - 1)
            throw new IllegalArgumentException("No such index: " + e.v);

        if (!neighbors.get(e.u).contains(e)) 
        {
            neighbors.get(e.u).add(e);
            return true;
        }
        else 
        {
            return false;
        }
    }

    /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
    * Method       addEdge
    * Description  Adds a directed edge from vertex u to vertex v by creating a 
    *              new Edge object and delegating to the protected addEdge(Edge) 
    *              method for validation and insertion into the adjacency list.
    * Date         11/25/2025
    * History Log  
    * @author      <i>Derek Nguyen</i>
    * @param       u the index of the source vertex
    * @param       v the index of the destination vertex
    * @return      boolean - true if the edge was successfully added; false 
    *              if it already exists in the graph
    * @see         Algorithms.AbstractGraph#addEdge(Algorithms.AbstractGraph.Edge)
    *~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
    @Override
    public boolean addEdge(int u, int v) 
    {
        return addEdge(new Edge(u, v));
    }

    /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
    * Class        Edge
    * Description  Represents a directed edge in the graph by storing its source 
    *              vertex u and destination vertex v, serving as the fundamental 
    *              connection structure used by adjacency lists.
    * Date         11/25/2025
    * History Log  
    * @author      <i>Derek Nguyen</i>
    *~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
    public static class Edge 
    {
        public int u; // Starting vertex of the edge
        public int v; // Ending vertex of the edge

        /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
        * Constructor  Edge
        * Description  Creates an Edge instance representing a directed 
        *              connection from vertex u to vertex v.
        * Date         11/25/2025
        * History Log  
        * @author      <i>Derek Nguyen</i>
        * @param       u the starting vertex of the edge
        * @param       v the ending vertex of the edge
        *~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
        public Edge(int u, int v) 
        {
            this.u = u;
            this.v = v;
        }

        /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
        * Method       equals
        * Description  Determines whether this edge is equal to another object 
        *              by comparing both the source and destination vertex 
        *              indices for an exact match.
        * Date         11/25/2025
        * History Log  
        * @author      <i>Derek Nguyen</i>
        * @param       o the object to compare with this edge
        * @return      boolean -- true if the edges have the same u and v values; 
        *              false otherwise
        * @see         Algorithms.AbstractGraph.Edge
        *~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
        public boolean equals(Object o) 
        {
            return u == ((Edge)o).u && v == ((Edge)o).v; 
        }
    }

    /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
    * Method       dfs
    * Description  Performs a depth-first search starting at the specified
    *              vertex, recursively visiting unvisited neighbors to build
    *              a DFS search tree containing parent links and the order
    *              in which vertices are explored.
    * Date         11/25/2025
    * History Log
    * @author      <i>Derek Nguyen</i>
    * @param       v the starting vertex index for the DFS traversal
    * @return      a Tree object representing the DFS search tree
    * @see         Algorithms.AbstractGraph#dfs(int, int[], List, boolean[])
    * @see         Algorithms.AbstractGraph.Tree
    *~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
    @Override
    public Tree dfs(int v) 
    {
        List<Integer> searchOrder = new ArrayList<>();
        int[] parent = new int[vertices.size()];
        for (int i = 0; i < parent.length; i++)
            parent[i] = -1; // Initialize parent[i] to -1

        // Mark visited vertices
        boolean[] isVisited = new boolean[vertices.size()];

        // Recursively search
        dfs(v, parent, searchOrder, isVisited);

        // Return a search tree
        return new Tree(v, parent, searchOrder);
    }

    /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
    * Method       dfs
    * Description  Recursively performs a depth-first search from the given 
    *              vertex by marking it visited, recording it in the search 
    *              order, and exploring all unvisited adjacent vertices while 
    *              updating their parent links.
    * Date         11/25/2025
    * History Log  
    * @author      <i>Derek Nguyen</i>
    * @param       u            the current vertex being visited
    * @param       parent       an array storing each vertex's parent in the DFS tree
    * @param       searchOrder  a list recording the order in which vertices are visited
    * @param       isVisited    a boolean array marking visited vertices
    * @see         Algorithms.AbstractGraph#dfs(int)
    *~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
    private void dfs(int u, int[] parent, List<Integer> searchOrder,
        boolean[] isVisited) 
    {
        // Store the visited vertex
        searchOrder.add(u);
        isVisited[u] = true; // Vertex v visited

        for (Edge e : neighbors.get(u)) 
        {
            if (!isVisited[e.v]) 
            {
                parent[e.v] = u; // The parent of vertex e.v is u
                dfs(e.v, parent, searchOrder, isVisited); // Recursive search
            }
        }
    }

    /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
    * Method       bfs
    * Description  Performs a breadth-first search starting from the specified 
    *              vertex by visiting neighbors level-by-level using a queue, 
    *              marking vertices as visited, building parent relationships, 
    *              and recording the order in which vertices are explored to 
    *              produce a BFS search tree.
    * Date         11/25/2025
    * History Log  
    * @author      <i>Derek Nguyen</i>
    * @param       v the starting vertex index for the BFS traversal
    * @return      a Tree object representing the BFS search tree
    * @see         Algorithms.AbstractGraph#bfs(int)
    *~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
    @Override
    public Tree bfs(int v) 
    {
        List<Integer> searchOrder = new ArrayList<>();
        int[] parent = new int[vertices.size()];
        for (int i = 0; i < parent.length; i++)
          parent[i] = -1; // Initialize parent[i] to -1

        java.util.LinkedList<Integer> queue =
            new java.util.LinkedList<>(); // list used as a queue
        boolean[] isVisited = new boolean[vertices.size()];
        queue.offer(v); // Enqueue v
        isVisited[v] = true; // Mark it visited

        while (!queue.isEmpty()) 
        {
            int u = queue.poll(); // Dequeue to u
            searchOrder.add(u); // u searched
            for (Edge e: neighbors.get(u)) 
            {
                if (!isVisited[e.v]) 
                {
                    queue.offer(e.v); // Enqueue w
                    parent[e.v] = u; // The parent of w is u
                    isVisited[e.v] = true; // Mark it visited
                }
            }
        }

        return new Tree(v, parent, searchOrder);
    }

    /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
    <pre>
    * Class        Tree
    * Description  Represents a search tree generated by a DFS or BFS traversal, 
    *              storing the root vertex, the parent of each vertex, and the 
    *              order in which vertices were visited, providing structured 
    *              access to traversal results.
    * Date         11/25/2025
    * History Log  
    * @author      <i>Derek Nguyen</i>
    * @see         Algorithms.AbstractGraph#dfs(int)
    * @see         Algorithms.AbstractGraph#bfs(int)
    </pre>
    *~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
    public class Tree 
    {
        private int root; // The root of the tree
        private int[] parent; // Store the parent of each vertex
        private List<Integer> searchOrder; // Store the search order

        /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
        * Method       Tree
        * Description  Creates a Tree object by assigning the root vertex, the 
        *              parent array that defines the traversal structure, and the 
        *              list capturing the order in which vertices were visited.
        * Date         11/25/2025
        * History Log  
        * @author      <i>Derek Nguyen</i>
        * @param       root         the starting vertex of the traversal
        * @param       parent       an array specifying each vertex's parent
        * @param       searchOrder  a list representing the order of visited vertices
        *~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
        public Tree(int root, int[] parent, List<Integer> searchOrder) 
        {
            this.root = root;
            this.parent = parent;
            this.searchOrder = searchOrder;
        }

        /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
        * Method       getRoot
        * Description  Returns the root vertex of the search tree produced by a 
        *              DFS or BFS traversal.
        * Date         11/25/2025
        * History Log  
        * @author      <i>Derek Nguyen</i>
        * @return      the root vertex index of the search tree
        *~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
        public int getRoot() 
        {
            return root;
        }

        /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
        * Method       getParent
        * Description  Returns the parent of the specified vertex in the search 
        *              tree, or -1 if the vertex has no parent.
        * Date         11/25/2025
        * History Log  
        * @author      <i>Derek Nguyen</i>
        * @param       v the vertex whose parent is requested
        * @return      the parent vertex index of v
        *~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
        public int getParent(int v) 
        {
            return parent[v];
        }

        /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
        * Method       getSearchOrder
        * Description  Returns the list representing the order in which vertices 
        *              were visited during the traversal that produced this tree.
        * Date         11/25/2025
        * History Log  
        * @author      <i>Derek Nguyen</i>
        * @return      a List of vertex indices in visitation order
        *~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
        public List<Integer> getSearchOrder() 
        {
            return searchOrder;
        }

        /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
        * Method       getNumberOfVerticesFound
        * Description  Returns the total number of vertices that were visited.
        * Date         11/25/2025
        * History Log  
        * @author      <i>Derek Nguyen</i>
        * @return      the number of vertices discovered in the traversal
        *~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
        public int getNumberOfVerticesFound() 
        {
            return searchOrder.size();
        }

        /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
        * Method       getPath
        * Description  Constructs and returns the path from the specified vertex 
        *              to the root of the search tree.
        * Date         11/25/2025
        * History Log  
        * @author      <i>Derek Nguyen</i>
        * @param       index the starting vertex
        * @return      a List of vertices representing the path to the root
        *~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
        public List<V> getPath(int index) 
        {
            ArrayList<V> path = new ArrayList<>();

            do 
            {
                path.add(vertices.get(index));
                index = parent[index];
            }
            while (index != -1);

            return path;
        }

        /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
        * Method       printPath
        * Description  Prints the path from the root of the search tree to the 
        *              specified vertex.
        * Date         11/25/2025
        * History Log  
        * @author      <i>Derek Nguyen</i>
        * @param       index the destination vertex whose root-to-vertex path 
        *                   will be printed
        *~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
        public void printPath(int index) 
        {
            List<V> path = getPath(index);
            System.out.print("A path from " + vertices.get(root) + " to " +
                vertices.get(index) + ": ");
            for (int i = path.size() - 1; i >= 0; i--)
                System.out.print(path.get(i) + " ");
        }
        
        /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
        * Method       displayPath
        * Description  Builds and returns a formatted string representing the path 
        *              from the root of the search tree to the specified vertex.
        * Date         11/25/2025
        * History Log  
        * @author      <i>Derek Nguyen</i>
        * @param       index the destination vertex
        * @return      a String describing the path from the root to the given vertex
        *~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
        public String displayPath(int index)
        {
            StringBuilder output = new StringBuilder("A path from " + 
                vertices.get(root) + " to " + vertices.get(index) + ": ");
            List<V> path = getPath(index);
            for (int i = path.size() - 1; i >= 0; i--)
                output.append(path.get(i) + " ");
            return output.toString();
        }
        
        /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
        <pre>
        * Method       printTree
        * Description  Prints the root of the search tree followed by all edges in 
        *              the tree.
        * Date         11/25/2025
        * History Log  
        * @author      <i>Derek Nguyen</i>
        </pre>
        *~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
        public void printTree() 
        {
            System.out.println("Root is: " + vertices.get(root));
            System.out.print("Edges: ");
            for (int i = 0; i < parent.length; i++) 
            {
                if (parent[i] != -1) 
                {
                    // Display an edge
                    System.out.print("(" + vertices.get(parent[i]) + ", " +
                        vertices.get(i) + ") ");
                }
            }
            System.out.println();
        }
        
        /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
        <pre>
         *  Method              printTree
         *  Description         Print the whole tree and return a string representation.
         *  Date                12/2/2025
         *  History Log         
         *  @author             <i>Derek Nguyen</i>
         *  @param              out StringBuffer
         *  @return             out StringBuffer
         </pre>
        *~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
        public StringBuffer printTree(StringBuffer out)
        {
            out = new StringBuffer();      // clear
            out.append("Root is: " + vertices.get(root));
            out.append("\nMST Edges: ");
            for (int i = 0; i < parent.length; i++)
            {
                if (parent[i] != -1)
                {
                    // Display an edge
                    out.append("(" + vertices.get(parent[i]) + ", " +
                            vertices.get(i) + ") ");
                }
            }
            out.append("\n");
            return out;
        }
    }
}
