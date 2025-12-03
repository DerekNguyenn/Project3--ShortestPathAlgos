package Algorithms;

/**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
<pre>
* Class        WeightedEdge.java
* Description  Extands the Edge class defined in Abstract class and implements
*              the Comparable interface.
* Platform     JDK 24.0.2; Apache NetBeans IDE 27; Windows 10
* Course       CS 143
* Hourse       1 hours and 9 minutes
* Date         12/2/2025
* History Log  
* @author	<i>Derek Nguyen</i>
* @version 	%1% %0%
* @see     	javax.swing.JFrame
* @see         java.awt.Toolkit 
</pre>
*~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
public class WeightedEdge extends AbstractGraph.Edge
    implements Comparable<WeightedEdge> 
{
    public double weight; // The weight on edge (u, v)

    /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
     *<pre>
     * Constructor  WeightedEdge()-constructor
     * Description  Create a weighted edge on (u, v).
     * Date         12/2/2025
     * History Log  
     * @author      <i>Derek Nguyen</i>
     * @param       u int
     * @param       v int
     * @param       weight double
     *</pre>
    *~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/ 
    public WeightedEdge(int u, int v, double weight) 
    {
        super(u, v);
        this.weight = weight;
    }

    /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
     *<pre>
     * Constructor  compareTo()
     * Description  Compare two edges on weights.
     * Date         12/2/2025
     * History Log  
     * @author      <i>Derek Nguyen</i>
     * @param       edge WeightedEdge
     * @return      -1, 0, or 1 int
     *</pre>
    *~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/ 
    @Override
    public int compareTo(WeightedEdge edge) 
    {
        if (weight > edge.weight) 
        {
            return 1;
        }
        else if (weight == edge.weight) 
        {
            return 0;
        }
        else 
        {
            return -1;
        }
    }
}
