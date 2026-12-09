import javax.swing.*;
import java.awt.*;
/**
 * Write a description of class GraphMaker here.
 *
 * @author (your name)
 * @version (a version number or a date)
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
    protected int getChartWidth() {
        return getWidth() - (2* padding);
    }
    protected int getChartHeight() {
        return getHeight() - (2*padding);
    }
    @Override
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
    public int normalize(double min, double max, double value) {
        return (int) ((value - min)/(max - min) * getChartHeight());
    }
    public int normalizeX(double min, double max, double value) {
        return (int) ((value - min) / (max - min) * getChartWidth());
    }
    public abstract void drawGraph(Graphics2D g2);
}