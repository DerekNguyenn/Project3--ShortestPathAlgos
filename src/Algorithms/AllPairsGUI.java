package Algorithms;

import java.awt.Toolkit;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import javax.swing.JFileChooser;
import javax.swing.JOptionPane;
import javax.swing.filechooser.FileNameExtensionFilter;

/**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
 *<pre>
 * Class        AllPairsGUI.java
 * Description  A class representing the GUI used in the Shortest Paths application. 
 *              This program allows users to select weighted edge files, display
 *              graph information, and run the three shortest path algorithms with
 *              their results.
 * Platform     JDK 24.0.2; Apache NetBeans IDE 27; Windows 10
 * Course       CS 143
 * Hours        5 hours and 45 minutes
 * Date         12/2/2025
 * History Log  
 * @author	<i>Derek Nguyen</i>
 * @version 	%1% %0%
 * @see     	javax.swing.JFrame
 * @see         java.awt.Toolkit 
 *</pre>
*~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
public class AllPairsGUI extends javax.swing.JFrame
{
    private String edgesFile = "src/Data/Edges0.txt"; // Default path
    private List<WeightedEdge> list;
    private WeightedGraph<Integer> graph;
    private int numberOfVertices = 0, index = 0;
    
    // Main output and individual algorithm-specific output buffers
    private StringBuffer output = new StringBuffer();
    private StringBuffer dijkstraOutputBuffer = new StringBuffer();
    private StringBuffer floydOutputBuffer = new StringBuffer();
    private StringBuffer aStarOutputBuffer = new StringBuffer();
    
    // Runtime measurements (in ms)
    private double dijkstraTime;
    private double fwTime;
    private double aStarTime;
    
    // Boolean state to track if the file was successfully read and parsed
    private boolean readFileSuccess = false;
    
    /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
     *<pre>
     * Constructor  AllPairsGUI()-default constructor
     * Description  Create an instance of the GUI form, set icon image, set
     *              default button, and instantiate list and graph.
     * Date         11/14/2025
     * History Log  
     * @author      <i>Derek Nguyen</i>
    *</pre>
    *~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/ 
    public AllPairsGUI()
    {
        initComponents();
        //set image
        this.setIconImage(Toolkit.getDefaultToolkit().getImage("src/Images/Cities_tiny.png"));
        //set default button
        this.getRootPane().setDefaultButton(displayJButton);    
        list = new ArrayList<>();  
        graph = new WeightedGraph<>(list, numberOfVertices);     
    }
    
    /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
     *<pre>
     * Method       readFromFile()
     * Description  Reads a weighted edge text file, parses all vertex and edge 
     *              information, validates the input, and constructs the list 
     *              of WeightedEdge objects used to build the graph.
     * Date         11/14/2025
     * History Log
     * @author      <i>Derek Nguyen</i>
     * @param       textFile String
     * @throws      Exception if the file is missing or contains erroneous data
     *</pre>
     *~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
    private void readFromFile(String edgesFile) throws Exception
    {
        // Reset state
        numberOfVertices = 0;
        list.clear();
        
        try
        {
            File file = new File(edgesFile);
            Scanner inFile = new Scanner(file);
            
            String line = inFile.nextLine(); // First line = vertice count
            
            if (!Validation.isValidVertexCount(line))
            {
                JOptionPane.showMessageDialog(null,
                        "Invalid number of vertices.", 
                        "Input Error", JOptionPane.ERROR_MESSAGE);
                readFileSuccess = false;
                return;
            }
            
            numberOfVertices = Integer.parseInt(line);
            
            while (inFile.hasNext())
            {
                line = inFile.nextLine().trim();
                if (line.isEmpty()) continue;
                
                 // Validate the entire line before parsing
                if (!Validation.isValidEdgeLine(line, numberOfVertices))
                {
                    JOptionPane.showMessageDialog(null,
                            "Invalid edge format:\n" + line,
                            "Input Error", JOptionPane.ERROR_MESSAGE);
                    readFileSuccess = false;
                    return;
                }
                
                String[] tokens = line.split("[\\|+]"); //Split line at |

                for (int i = 0; i < tokens.length; i++)
                {
                    line = tokens[i].trim();
                    String[] commaTokens = line.split("[\\,+]"); //Split line at ,
                    int u = Integer.parseInt(commaTokens[0].trim());
                    int v = Integer.parseInt(commaTokens[1].trim());
                    double w = Integer.parseInt(commaTokens[2].trim());
                    
                    // Check for negative weights
                    if (w < 0) 
                    {
                        JOptionPane.showMessageDialog(null, "Input error -- Dijkstra and A* "
                                + "require non-negative weights.", "Negative Weights Found Error", 
                                JOptionPane.ERROR_MESSAGE);
                        readFileSuccess = false;
                        return;
                    }
                    
                    // Undirected graph; add both directions
                    list.add(new WeightedEdge(u, v, w));
                    list.add(new WeightedEdge(v, u, w));
                }
            }
            
            readFileSuccess = true;
            inFile.close();
        }
        catch(FileNotFoundException fnexp)
        {
            readFileSuccess = false;
            JOptionPane.showMessageDialog(null, "Input error -- File not found.",
                    "File Not Found Error!", JOptionPane.ERROR_MESSAGE);
        }
        catch (Exception exp) 
        {
            readFileSuccess = false;
            JOptionPane.showMessageDialog(null, "Error reading file: " + exp.getMessage(),
                    "File Read Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        titleJLabel = new javax.swing.JLabel();
        fileJLabel = new javax.swing.JLabel();
        filesJComboBox = new javax.swing.JComboBox<>();
        controlJPanel = new javax.swing.JPanel();
        quitJButton = new javax.swing.JButton();
        resultsScrollPane = new javax.swing.JScrollPane();
        resultsJTextArea = new javax.swing.JTextArea();
        jPanel1 = new javax.swing.JPanel();
        dijkstraJButton = new javax.swing.JButton();
        fwJButton = new javax.swing.JButton();
        aStarJButton = new javax.swing.JButton();
        displayJButton = new javax.swing.JButton();
        personJMenuBar = new javax.swing.JMenuBar();
        fileJMenu = new javax.swing.JMenu();
        newJMenuItem = new javax.swing.JMenuItem();
        showPictureOfGraphsJMenuItem = new javax.swing.JMenuItem();
        fileJSeparator = new javax.swing.JPopupMenu.Separator();
        saveMenuItem = new javax.swing.JMenuItem();
        printMenuItem = new javax.swing.JMenuItem();
        quitJMenuItem = new javax.swing.JMenuItem();
        algorithmsJMenu = new javax.swing.JMenu();
        dijkstraJMenuItem = new javax.swing.JMenuItem();
        fwJMenuItem = new javax.swing.JMenuItem();
        aStarJMenuItem = new javax.swing.JMenuItem();
        helpMenu = new javax.swing.JMenu();
        aboutJMenuItem = new javax.swing.JMenuItem();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Shortest Path Algorithms");
        setResizable(false);

        titleJLabel.setFont(new java.awt.Font("Tempus Sans ITC", 2, 42)); // NOI18N
        titleJLabel.setForeground(new java.awt.Color(0, 102, 102));
        titleJLabel.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Images/Cities_small.png"))); // NOI18N
        titleJLabel.setText("Shortest Paths Algorithms");

        fileJLabel.setFont(new java.awt.Font("Tahoma", 0, 16)); // NOI18N
        fileJLabel.setText("Select File:");

        filesJComboBox.setFont(new java.awt.Font("Tahoma", 0, 16)); // NOI18N
        filesJComboBox.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Edges0.txt", "Edges1.txt", "Edges2.txt", "Edges3.txt", "Edges4.txt" }));

        controlJPanel.setLayout(new java.awt.GridLayout(1, 2, 3, 3));

        quitJButton.setBackground(new java.awt.Color(255, 255, 204));
        quitJButton.setFont(new java.awt.Font("Tahoma", 0, 16)); // NOI18N
        quitJButton.setMnemonic('Q');
        quitJButton.setText("Quit");
        quitJButton.setToolTipText("End the Application");
        quitJButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                quitJButtonActionPerformed(evt);
            }
        });
        controlJPanel.add(quitJButton);

        resultsJTextArea.setEditable(false);
        resultsJTextArea.setBackground(new java.awt.Color(240, 240, 240));
        resultsJTextArea.setColumns(20);
        resultsJTextArea.setFont(new java.awt.Font("Verdana", 0, 16)); // NOI18N
        resultsJTextArea.setLineWrap(true);
        resultsJTextArea.setRows(5);
        resultsJTextArea.setWrapStyleWord(true);
        resultsScrollPane.setViewportView(resultsJTextArea);

        jPanel1.setLayout(new java.awt.GridLayout(1, 3, 15, 0));

        dijkstraJButton.setBackground(new java.awt.Color(255, 255, 204));
        dijkstraJButton.setFont(new java.awt.Font("Tahoma", 0, 16)); // NOI18N
        dijkstraJButton.setMnemonic('D');
        dijkstraJButton.setText("Dijkstra");
        dijkstraJButton.setToolTipText("Show results of Dijkstra's algorithm");
        dijkstraJButton.setEnabled(false);
        dijkstraJButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                dijkstraJButtonActionPerformed(evt);
            }
        });
        jPanel1.add(dijkstraJButton);

        fwJButton.setBackground(new java.awt.Color(255, 255, 204));
        fwJButton.setFont(new java.awt.Font("Tahoma", 0, 16)); // NOI18N
        fwJButton.setMnemonic('W');
        fwJButton.setText("Floyd-Warshall");
        fwJButton.setToolTipText("Show results of the Floyd-Warshall algorithm");
        fwJButton.setEnabled(false);
        fwJButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                fwJButtonActionPerformed(evt);
            }
        });
        jPanel1.add(fwJButton);

        aStarJButton.setBackground(new java.awt.Color(255, 255, 204));
        aStarJButton.setFont(new java.awt.Font("Tahoma", 0, 16)); // NOI18N
        aStarJButton.setMnemonic('A');
        aStarJButton.setText("A*");
        aStarJButton.setToolTipText("Show results of the A* algorithm");
        aStarJButton.setEnabled(false);
        aStarJButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                aStarJButtonActionPerformed(evt);
            }
        });
        jPanel1.add(aStarJButton);

        displayJButton.setBackground(new java.awt.Color(255, 255, 204));
        displayJButton.setFont(new java.awt.Font("Tahoma", 0, 16)); // NOI18N
        displayJButton.setMnemonic('g');
        displayJButton.setText("Display");
        displayJButton.setToolTipText("Show results");
        displayJButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                displayJButtonActionPerformed(evt);
            }
        });

        fileJMenu.setMnemonic('F');
        fileJMenu.setText("File");

        newJMenuItem.setAccelerator(javax.swing.KeyStroke.getKeyStroke(java.awt.event.KeyEvent.VK_N, java.awt.event.InputEvent.CTRL_DOWN_MASK));
        newJMenuItem.setMnemonic('N');
        newJMenuItem.setText("New");
        newJMenuItem.setToolTipText("Load new Edges.txt file");
        newJMenuItem.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                newJMenuItemActionPerformed(evt);
            }
        });
        fileJMenu.add(newJMenuItem);

        showPictureOfGraphsJMenuItem.setAccelerator(javax.swing.KeyStroke.getKeyStroke(java.awt.event.KeyEvent.VK_G, java.awt.event.InputEvent.CTRL_DOWN_MASK));
        showPictureOfGraphsJMenuItem.setMnemonic('G');
        showPictureOfGraphsJMenuItem.setText("Show Graph");
        showPictureOfGraphsJMenuItem.setToolTipText("Show picture of graphs");
        showPictureOfGraphsJMenuItem.setEnabled(false);
        showPictureOfGraphsJMenuItem.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                showPictureOfGraphsJMenuItemActionPerformed(evt);
            }
        });
        fileJMenu.add(showPictureOfGraphsJMenuItem);
        fileJMenu.add(fileJSeparator);

        saveMenuItem.setAccelerator(javax.swing.KeyStroke.getKeyStroke(java.awt.event.KeyEvent.VK_S, java.awt.event.InputEvent.CTRL_DOWN_MASK));
        saveMenuItem.setMnemonic('S');
        saveMenuItem.setText("Save");
        saveMenuItem.setToolTipText("Print edges and shortest paths");
        saveMenuItem.setEnabled(false);
        saveMenuItem.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                saveMenuItemActionPerformed(evt);
            }
        });
        fileJMenu.add(saveMenuItem);

        printMenuItem.setAccelerator(javax.swing.KeyStroke.getKeyStroke(java.awt.event.KeyEvent.VK_P, java.awt.event.InputEvent.CTRL_DOWN_MASK));
        printMenuItem.setMnemonic('P');
        printMenuItem.setText("Print Form");
        printMenuItem.setToolTipText("Print Form as GUI");
        printMenuItem.setEnabled(false);
        printMenuItem.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                printMenuItemActionPerformed(evt);
            }
        });
        fileJMenu.add(printMenuItem);

        quitJMenuItem.setAccelerator(javax.swing.KeyStroke.getKeyStroke(java.awt.event.KeyEvent.VK_Q, java.awt.event.InputEvent.CTRL_DOWN_MASK));
        quitJMenuItem.setMnemonic('Q');
        quitJMenuItem.setText("Quit");
        quitJMenuItem.setToolTipText("Exit the application");
        quitJMenuItem.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                quitJMenuItemActionPerformed(evt);
            }
        });
        fileJMenu.add(quitJMenuItem);

        personJMenuBar.add(fileJMenu);

        algorithmsJMenu.setMnemonic('A');
        algorithmsJMenu.setText("Algorithms");
        algorithmsJMenu.setToolTipText("");

        dijkstraJMenuItem.setAccelerator(javax.swing.KeyStroke.getKeyStroke(java.awt.event.KeyEvent.VK_D, java.awt.event.InputEvent.CTRL_DOWN_MASK));
        dijkstraJMenuItem.setMnemonic('D');
        dijkstraJMenuItem.setText("Dikjstra");
        dijkstraJMenuItem.setToolTipText("View shortest paths using Dikjstra");
        dijkstraJMenuItem.setEnabled(false);
        dijkstraJMenuItem.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                dijkstraJMenuItemActionPerformed(evt);
            }
        });
        algorithmsJMenu.add(dijkstraJMenuItem);

        fwJMenuItem.setAccelerator(javax.swing.KeyStroke.getKeyStroke(java.awt.event.KeyEvent.VK_F, java.awt.event.InputEvent.CTRL_DOWN_MASK));
        fwJMenuItem.setMnemonic('F');
        fwJMenuItem.setText("Floyd-Warshall");
        fwJMenuItem.setToolTipText("View shortest paths using Floyd-Warshall");
        fwJMenuItem.setEnabled(false);
        fwJMenuItem.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                fwJMenuItemActionPerformed(evt);
            }
        });
        algorithmsJMenu.add(fwJMenuItem);

        aStarJMenuItem.setAccelerator(javax.swing.KeyStroke.getKeyStroke(java.awt.event.KeyEvent.VK_A, java.awt.event.InputEvent.CTRL_DOWN_MASK));
        aStarJMenuItem.setMnemonic('A');
        aStarJMenuItem.setText("A*");
        aStarJMenuItem.setToolTipText("View shortest paths using A*");
        aStarJMenuItem.setEnabled(false);
        aStarJMenuItem.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                aStarJMenuItemActionPerformed(evt);
            }
        });
        algorithmsJMenu.add(aStarJMenuItem);

        personJMenuBar.add(algorithmsJMenu);

        helpMenu.setMnemonic('H');
        helpMenu.setText("Help");

        aboutJMenuItem.setMnemonic('A');
        aboutJMenuItem.setText("About");
        aboutJMenuItem.setToolTipText("Show About form");
        aboutJMenuItem.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                aboutJMenuItemActionPerformed(evt);
            }
        });
        helpMenu.add(aboutJMenuItem);

        personJMenuBar.add(helpMenu);

        setJMenuBar(personJMenuBar);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(72, 72, 72)
                        .addComponent(fileJLabel)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(filesJComboBox, javax.swing.GroupLayout.PREFERRED_SIZE, 244, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(displayJButton, javax.swing.GroupLayout.PREFERRED_SIZE, 187, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(controlJPanel, javax.swing.GroupLayout.PREFERRED_SIZE, 187, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(16, 16, 16)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(resultsScrollPane, javax.swing.GroupLayout.DEFAULT_SIZE, 856, Short.MAX_VALUE)
                            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(130, 130, 130)
                        .addComponent(titleJLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 694, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(16, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(9, 9, 9)
                .addComponent(titleJLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 67, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(filesJComboBox, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(fileJLabel)
                        .addComponent(displayJButton, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(controlJPanel, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(resultsScrollPane, javax.swing.GroupLayout.PREFERRED_SIZE, 380, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 14, Short.MAX_VALUE)
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents
    
    /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
     *<pre>
     * Method       printJMenuItemActionPerformed()
     * Description  Event handler to print the for as a GUI. Calls the
     *              PrintUtilities class static printComponent method.
     * @author      <i>Derek Nguyen</i>
     * Date         11/14/2025
     * History Log  
    *</pre>
    *~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
    private void printMenuItemActionPerformed(java.awt.event.ActionEvent evt)//GEN-FIRST:event_printMenuItemActionPerformed
    {//GEN-HEADEREND:event_printMenuItemActionPerformed
        PrintUtilities.printComponent(this);
    }//GEN-LAST:event_printMenuItemActionPerformed
    
    /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
     *<pre>
     * Method       quitJMenuItemActionPerformed()
     * Description  Event handler to end the application. Calls the quitJButton
     *              doClick event handler,
     * @author      <i>Derek Nguyen</i>
     * Date         11/14/2025
     * History Log     
    *</pre>
    *~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
    private void quitJMenuItemActionPerformed(java.awt.event.ActionEvent evt)//GEN-FIRST:event_quitJMenuItemActionPerformed
    {//GEN-HEADEREND:event_quitJMenuItemActionPerformed
        quitJButton.doClick();
    }//GEN-LAST:event_quitJMenuItemActionPerformed
    /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
     *<pre>
     * Method       aboutJMenuItemActionPerformed()
     * Description  Create an About form and show it. 
     * @param       evt java.awt.event.KeyEvent
     * @author      <i>Derek Nguyen</i>
     * Date         11/14/2025
     * History Log  
    *</pre>
    *~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
    private void aboutJMenuItemActionPerformed(java.awt.event.ActionEvent evt)//GEN-FIRST:event_aboutJMenuItemActionPerformed
    {//GEN-HEADEREND:event_aboutJMenuItemActionPerformed
        About aboutWindow = new About(this, true);
        aboutWindow.setVisible(true);
    }//GEN-LAST:event_aboutJMenuItemActionPerformed

   /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
     *<pre>
     * Method       quitJButtonActionPerformed()
     * Description  Event handler to end the application.
     * @author      <i>Derek Nguyen</i>
     * Date         11/14/2025
     * History Log     
    *</pre>
    *~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
    private void quitJButtonActionPerformed(java.awt.event.ActionEvent evt)//GEN-FIRST:event_quitJButtonActionPerformed
    {//GEN-HEADEREND:event_quitJButtonActionPerformed
        System.exit(0);        
    }//GEN-LAST:event_quitJButtonActionPerformed

    /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
     *<pre>
     * Method       showPictureOfGraphsMenuItemActionPerformed()
     * Description  Display the picture of the graph.
     * @author      <i>Derek Nguyen</i>
     * Date         11/14/2025
     * History Log
     * @param       evt java.awt.event.KeyEvent
    *</pre>
    *~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
    private void showPictureOfGraphsJMenuItemActionPerformed(java.awt.event.ActionEvent evt)//GEN-FIRST:event_showPictureOfGraphsJMenuItemActionPerformed
    {//GEN-HEADEREND:event_showPictureOfGraphsJMenuItemActionPerformed
        int index = filesJComboBox.getSelectedIndex();
        new ShowGraph(index).setVisible(true);
    }//GEN-LAST:event_showPictureOfGraphsJMenuItemActionPerformed
    
    /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
     *<pre>
     * Method       displayJButtonActionPerformed()
     * Description  Event handler to start the application. Calls readFromFile
     *              to the edges text files and createGraph to create the weighted 
     *              graph. All three shortest-path algorithms (Dijkstra, Floyd-Warshall,
     *              and A*) are ran with their runtimes recorded.
     * @author      <i>Derek Nguyen</i>
     * Date         11/14/2025
     * History Log     
     * @param   evt java.awt.event.KeyEvent
     * @throws  Exception if graph creation or file reading fails
     * @see     #readFromFile(String)
     * @see     #createGraph()
     * @see     appendTimesToResults()
    *</pre>
    *~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
    private void displayJButtonActionPerformed(java.awt.event.ActionEvent evt)//GEN-FIRST:event_displayJButtonActionPerformed
    {//GEN-HEADEREND:event_displayJButtonActionPerformed
        try
        {
            resultsJTextArea.setText(""); // clear old results   
            output = new StringBuffer();
            int index = filesJComboBox.getSelectedIndex();
            edgesFile = "./src/Data/Edges" + index + ".txt";
            readFromFile(edgesFile);
             
            if (!readFileSuccess) 
            {
                resultsJTextArea.setText("Cannot read edges."
                        + "\nPlease use a different file.");
            } 
            else 
            {
                createGraph();  //create the graph
            
                // Run Dijkstra's algorithm
                double start = System.nanoTime();
                dijkstraOutputBuffer = new StringBuffer(graph.displayDijkstraAllPairs());
                double end = System.nanoTime();
                dijkstraTime = (end - start) / 1_000_000.0; // convert to ms
                dijkstraOutputBuffer.append(String.format("Dijkstra Total Time: %.3f ms%n", dijkstraTime));

                // Run Floyd-Warshall algorithm
                start = System.nanoTime();
                floydOutputBuffer = new StringBuffer(graph.displayFWAllPairs());
                end = System.nanoTime();
                fwTime = (end - start) / 1_000_000.0; // convert to ms
                floydOutputBuffer.append(String.format("\nFloyd-Warshall Total Time: %.3f ms%n", fwTime));

                // Run A* algorithm
                start = System.nanoTime();
                aStarOutputBuffer = new StringBuffer(graph.displayAStarAllPairs());
                end = System.nanoTime();
                aStarTime = (end - start) / 1_000_000.0; // convert to ms
                aStarOutputBuffer.append(String.format("A* Total Time: %.3f ms%n", aStarTime));

                appendTimesToResults();
                resultsJTextArea.setText(output.toString());
                resultsJTextArea.setCaretPosition(0);

                // Enable buttons
                dijkstraJButton.setEnabled(true);
                fwJButton.setEnabled(true);
                aStarJButton.setEnabled(true);
                dijkstraJMenuItem.setEnabled(true);
                fwJMenuItem.setEnabled(true);
                aStarJMenuItem.setEnabled(true);
                showPictureOfGraphsJMenuItem.setEnabled(true);
                saveMenuItem.setEnabled(true);
                printMenuItem.setEnabled(true);
            }
        }
        catch(Exception exp)
        {
            exp.printStackTrace();
            JOptionPane.showMessageDialog(null, exp.getMessage(),
                "Cannot create graph", JOptionPane.INFORMATION_MESSAGE);
        }
    }//GEN-LAST:event_displayJButtonActionPerformed

    /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
    <pre>
     * Method       dijkstraJButtonActionPerformed
     * Description  Handles the Dijkstra button event by displaying the full 
     *              Dijkstra all-pairs shortest path output in a new dialog.
     * Date         12/1/2025
     * History Log  
     * @author      <i>Derek Nguyen</i>
     * @param       evt the ActionEvent triggered by clicking the Dijkstra button
     * @see         #displayJButtonActionPerformed(java.awt.event.ActionEvent)
    </pre>
    *~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
    private void dijkstraJButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_dijkstraJButtonActionPerformed
        new Display("Dijkstra's Algorithm", dijkstraOutputBuffer).setVisible(true);
    }//GEN-LAST:event_dijkstraJButtonActionPerformed

    /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
    <pre>
     * Method       fwJButtonActionPerformed
     * Description  Handles the Floyd-Warshall button event by displaying the full 
     *              Floyd-Warshall all-pairs shortest path output in a new dialog.
     * Date         11/25/2025
     * History Log  
     * @author      <i>Derek Nguyen</i>
     * @param       evt the ActionEvent triggered by clicking the Dijkstra button
     * @see         #displayJButtonActionPerformed(java.awt.event.ActionEvent)
    </pre>
    *~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
    private void fwJButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_fwJButtonActionPerformed
        new Display("Floyd-Warshall Algorithm", floydOutputBuffer).setVisible(true);
    }//GEN-LAST:event_fwJButtonActionPerformed

    /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
    <pre>
     * Method       aStarJButtonActionPerformed
     * Description  Handles the A* button event by displaying the full A* all-pairs
     *              shortest path output in a new dialog.
     * Date         12/1/2025
     * History Log  
     * @author      <i>Derek Nguyen</i>
     * @param       evt the ActionEvent triggered by clicking the Dijkstra button
     * @see         #displayJButtonActionPerformed(java.awt.event.ActionEvent)
    </pre>
    *~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
    private void aStarJButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_aStarJButtonActionPerformed
        new Display("A* Algorithm", aStarOutputBuffer).setVisible(true);
    }//GEN-LAST:event_aStarJButtonActionPerformed

    /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
    <pre>
     * Method       dijkstraJMenuItemActionPerformed
     * Description  Invokes the Dijkstra button's action.
     * Date         11/25/2025
     * History Log  
     * @author      <i>Derek Nguyen</i>
     * @param       evt the ActionEvent triggered by selecting the Dijkstra menu item
     * @see         #dijkstraJButtonActionPerformed(java.awt.event.ActionEvent)
    </pre>
    *~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
    private void dijkstraJMenuItemActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_dijkstraJMenuItemActionPerformed
        dijkstraJButton.doClick();
    }//GEN-LAST:event_dijkstraJMenuItemActionPerformed

    /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
    <pre>
     * Method       newJMenuItemActionPerformed
     * Description  Handles the New File menu item by opening a file chooser 
     *              restricted to .txt files, updating the currently selected 
     *              edges file, synchronizing the combo box selection, and 
     *              reloading the graph and results if a new file is chosen; 
     *              otherwise displays an error message.
     * Date         12/2/2025
     * History Log  
     * @author      <i>Derek Nguyen</i>
     * @param       evt the ActionEvent triggered by selecting the New File menu item
     * @see         javax.swing.JFileChooser
     * @see         #displayJButtonActionPerformed(java.awt.event.ActionEvent)
    </pre>
    *~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
    private void newJMenuItemActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_newJMenuItemActionPerformed
        try
        {
            JFileChooser chooser = new JFileChooser("src/Data");
            
            //Filter only txt files
            FileNameExtensionFilter filter = new FileNameExtensionFilter(
                    "Txt Files", "txt");
            chooser.setFileFilter(filter);
            
            int choice = chooser.showOpenDialog(null);
            if (choice == JFileChooser.APPROVE_OPTION)
            {
                File chosenFile = chooser.getSelectedFile();
                edgesFile = "src/Data/" + chosenFile.getName();
                filesJComboBox.setSelectedItem(chosenFile.getName());
                displayJButton.doClick();
            }
            else
            {
                JOptionPane.showMessageDialog(null, "Cannot find file",
                        "File Input Error", JOptionPane.WARNING_MESSAGE);
            }
        }
        catch(java.lang.IllegalArgumentException exp)
        {
            JOptionPane.showMessageDialog(null, "File is not in correct format.",
                "File Input Error", JOptionPane.WARNING_MESSAGE);
        }
    }//GEN-LAST:event_newJMenuItemActionPerformed

    /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
    <pre>
     * Method       fwJMenuItemActionPerformed
     * Description  Invokes the Floyd-Warshall button's action.
     * Date         12/1/2025
     * History Log  
     * @author      <i>Derek Nguyen</i>
     * @param       evt the ActionEvent triggered by selecting the Floyd-Warshall menu item
     * @see         #dijkstraJButtonActionPerformed(java.awt.event.ActionEvent)
    </pre>
    *~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
    private void fwJMenuItemActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_fwJMenuItemActionPerformed
        fwJButton.doClick();
    }//GEN-LAST:event_fwJMenuItemActionPerformed

    /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
    <pre>
     * Method       aStarJMenuItemActionPerformed
     * Description  Invokes the A* button's action.
     * Date         12/1/2025
     * History Log  
     * @author      <i>Derek Nguyen</i>
     * @param       evt the ActionEvent triggered by selecting the A* menu item
     * @see         #dijkstraJButtonActionPerformed(java.awt.event.ActionEvent)
    </pre>
    *~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
    private void aStarJMenuItemActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_aStarJMenuItemActionPerformed
        aStarJButton.doClick();
    }//GEN-LAST:event_aStarJMenuItemActionPerformed

    /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
    <pre>
     * Method       saveMenuItemActionPerformed
     * Description  Handles the Save menu item by opening a file chooser,
     *              determining an appropriate output filename, and writing 
     *              all accumulated results into a text file; displays success or error 
     *              messages based on the outcome.
     * Date         12/2/2025
     * History Log  
     * @author      <i>Derek Nguyen</i>
     * @param       evt the ActionEvent triggered by selecting the Save menu item
     * @throws      IOException if writing to the selected file fails
     * @see         javax.swing.JFileChooser
     * @see         java.io.FileWriter
    </pre>
    *~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
    private void saveMenuItemActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_saveMenuItemActionPerformed
        JFileChooser chooser = new JFileChooser();
        chooser.setDialogTitle("Save Results");

        int choice = chooser.showSaveDialog(this);
        if (choice != JFileChooser.APPROVE_OPTION)
            return;

        File file = chooser.getSelectedFile();
        
        // Default to .txt file if no file extension specified
        if (!file.getName().contains(".")) 
        {
            file = new File(file.getAbsolutePath() + ".txt");
        }

        // Append all StringBuffer results (algorithm ouputs + runtime comparison)
        try {
            FileWriter writer = new FileWriter(file);

            writer.append("==== GRAPH INFORMATION ====\n");
            writer.append(output.toString()).append("\n\n");

            writer.append("==== DIJKSTRA ALL-PAIRS ====\n");
            writer.append(dijkstraOutputBuffer.toString()).append("\n\n");

            writer.append("==== FLOYD–WARSHALL ALL-PAIRS ====\n");
            writer.append(floydOutputBuffer.toString()).append("\n\n");

            writer.append("==== A* ALL-PAIRS ====\n");
            writer.append(aStarOutputBuffer.toString()).append("\n\n");

            writer.append("===== ALGORITHM RUNTIMES =====\n");
            writer.append(String.format("Dijkstra: %.3f ms%n", dijkstraTime));
            writer.append(String.format("Floyd–Warshall: %.3f ms%n", fwTime));
            writer.append(String.format("A*: %.3f ms%n", aStarTime));

            JOptionPane.showMessageDialog(this, "Results saved successfully.",
                "Done", JOptionPane.INFORMATION_MESSAGE);

        } catch (IOException ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this, 
                "Error saving file:\n" + ex.getMessage(),
                "Save Error",
                JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_saveMenuItemActionPerformed
    
    /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
     *<pre>
     * Method       createGraph()
     * Description  Builds a WeightedGraph and updates the GUI display to show 
     *              the graph’s adjacency list.
     * @author      <i>Derek Nguyen</i>
     * Date         11/14/2025
     * History Log     
    *</pre>
    *~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
    public void createGraph()
    {
        resultsJTextArea.setText("");
        output = new StringBuffer();

        output.append("Graph loaded with " + numberOfVertices + ".\n");
        output.append("\nAdjacency List:\n");

        // Build graph using numeric vertex labels (0..n-1)
        WeightedGraph<Integer> graph = new WeightedGraph<>(list, numberOfVertices);
        this.graph = graph;

        // Append adjacency list
        output.append(graph.displayEdges());
        output.append("\n");

        // Display in GUI
        resultsJTextArea.setText(output.toString());
    }
    
    /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
    *<pre>
     * Method       main()
     * Description  Displays splash screen and the main GUI form.
     * @param       args are the command line strings
     * @author      <i>Derek Nguyen</i>
     * Date         11/14/2025
     * History Log  
     *</pre>
    *~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
    public static void main(String args[])
    {
        // Show splash screen
        Splash mySplash = new Splash(4000);     // duration = 5 seconds
        mySplash.showSplash();                  // show splash screen  
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try
        {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels())
            {
                if ("Nimbus".equals(info.getName()))
                {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex)
        {
            java.util.logging.Logger.getLogger(AllPairsGUI.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex)
        {
            java.util.logging.Logger.getLogger(AllPairsGUI.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex)
        {
            java.util.logging.Logger.getLogger(AllPairsGUI.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex)
        {
            java.util.logging.Logger.getLogger(AllPairsGUI.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable()
        {
            public void run()
            {
                new AllPairsGUI().setVisible(true);
            }
        });
    }
    
    /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
    <pre>
     * Method       appendTimesToResults
     * Description  Appends a formatted runtime summary for Dijkstra, 
     *              Floyd–Warshall, and A* algorithms to the main output 
     *              buffer.
     * Date         12/1/2025
     * History Log  
     * @author      <i>Derek Nguyen</i>
     * @see         #displayJButtonActionPerformed(java.awt.event.ActionEvent)
    </pre>
    *~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
    private void appendTimesToResults() 
    {
        output.append("Algorithm Runtime Summary:\n");
        output.append("------------------------------------\n");
        output.append("Dijkstra:        ").append(dijkstraTime).append(" ms\n");
        output.append("Floyd-Warshall:  ").append(fwTime).append(" ms\n");
        output.append("A*:              ").append(aStarTime).append(" ms\n\n");

        output.append("Click any algorithm button below to view its full shortest paths output.\n");
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton aStarJButton;
    private javax.swing.JMenuItem aStarJMenuItem;
    private javax.swing.JMenuItem aboutJMenuItem;
    private javax.swing.JMenu algorithmsJMenu;
    private javax.swing.JPanel controlJPanel;
    private javax.swing.JButton dijkstraJButton;
    private javax.swing.JMenuItem dijkstraJMenuItem;
    private javax.swing.JButton displayJButton;
    private javax.swing.JLabel fileJLabel;
    private javax.swing.JMenu fileJMenu;
    private javax.swing.JPopupMenu.Separator fileJSeparator;
    private javax.swing.JComboBox<String> filesJComboBox;
    private javax.swing.JButton fwJButton;
    private javax.swing.JMenuItem fwJMenuItem;
    private javax.swing.JMenu helpMenu;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JMenuItem newJMenuItem;
    private javax.swing.JMenuBar personJMenuBar;
    private javax.swing.JMenuItem printMenuItem;
    private javax.swing.JButton quitJButton;
    private javax.swing.JMenuItem quitJMenuItem;
    private javax.swing.JTextArea resultsJTextArea;
    private javax.swing.JScrollPane resultsScrollPane;
    private javax.swing.JMenuItem saveMenuItem;
    private javax.swing.JMenuItem showPictureOfGraphsJMenuItem;
    private javax.swing.JLabel titleJLabel;
    // End of variables declaration//GEN-END:variables

}
