import javax.swing.*;
import java.awt.*;
/*
* This is the abstract class that contains all the base information for a graph
* things like a title, padding, x and y labels, as well as the data you actually use.
 */
public abstract class GraphMaker extends JPanel {
    protected String title;
    protected int padding = 50;
    protected String xLabel;
    protected String yLabel;
    protected double[] xData;
    protected double[] yData;
    public GraphMaker(String title, String xLabel, String yLabel, double[] x, double[] y) {
        this.title = title;
        this.xData = x;
        this.yData = y;
        this.xLabel = xLabel;
        this.yLabel = yLabel;
        setBackground(Color.WHITE);
        setPreferredSize(new Dimension(500, 400));
    }
    //In case I want to change the data inside the graph.
    public void changeGraph(double[] xData, double[] yData) {
        if(xData.length == yData.length){
            this.xData = xData;
            this.yData = yData;
            repaint();
        }
        else{
            System.out.println("xData and yData have differing lengths");
        }
    }
    //This is for later sub-classes, just to simplogy calculations
    protected int getChartWidth() {
        return getWidth() - (2* padding);
    }
    protected int getChartHeight() {
        return getHeight() - (2*padding);
    }
    @Override
    //By overriding the paintComponent method, we can alter how the graph will actually look, this is from the Swing library
    protected final void paintComponent(Graphics g){
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g;
        
        g2.setColor(Color.BLACK);
        g2.setFont(new Font("Arial", Font.PLAIN, 14));
        g2.drawString(title, (getWidth() - padding) /2, padding);
        g2.drawLine(getWidth() - padding, getHeight() - padding, padding, getHeight() - padding);
        g2.drawLine(padding, getHeight() - padding, padding, padding);
        g2.drawString(xLabel, (getWidth() - padding)/2, getHeight() - padding/2);
        Graphics2D g3 = (Graphics2D) g2.create();
        g3.rotate(Math.toRadians(-90), getWidth() - padding/2, (getHeight() - padding)/2);
        g3.drawString(yLabel, getWidth() - padding/2, (getHeight() - padding)/2);
        drawGraph(g2);
        g3.dispose();
        
    }
    //Normalize is used in calculations to make sure things are the right fit.
    public int normalize(double min, double max, double value) {
        return (int) ((value - min)/(max - min) * getChartHeight());
    }
    public int normalizeX(double min, double max, double value) {
        return (int) ((value - min) / (max - min) * getChartWidth());
    }
//This function is what the sub-classes must implement, creating their own unique type of graph.
    public abstract void drawGraph(Graphics2D g2);
}
