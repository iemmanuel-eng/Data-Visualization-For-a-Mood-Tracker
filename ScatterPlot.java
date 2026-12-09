import java.awt.Graphics2D;
/*
* Scatterplot extends GraphMaker and adds to it, creating the scatter plot graph.
*/
public class ScatterPlot extends GraphMaker
{
    public ScatterPlot(String title, String xLabel, String yLabel, double[] x, double[] y){
        super(title, xLabel, yLabel, x, y);
    }
    @Override
    public void drawGraph(Graphics2D g2){
        //This calculates the mins and maxes so that they can be normalized later when drawing the graph
        double yMin = yData[0];
        double yMax = yData[0];
        double xMin = xData[0];
        double xMax = xData[0];
        for(double value : yData){
            yMin = Math.min(yMin, value);
            yMax = Math.max(yMax, value);
        }
        for(double value : xData){
            xMin = Math.min(xMin, value);
            xMax = Math.max(xMax, value);
        }
        for(int i = 0; i < (yData.length); i++){
            //This actually draws the graph
            int x = padding + normalizeX(xMin, xMax, xData[i]);
            int y = getHeight() - padding - normalize(yMin, yMax, yData[i]);
            g2.fillOval(x,y,5,5);
        }
    }
}
