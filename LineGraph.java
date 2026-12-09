import java.awt.*;

/*
* This class is for making a line graph, extending the superclass GraphMaker
*/
public class LineGraph extends GraphMaker
{
    boolean[] exercise;
    boolean[] assessments;
    boolean modified = false;
    public LineGraph(String title, String xLabel, String yLabel, double[] x, double[] y) {
        super(title, xLabel, yLabel, x, y);
    }
    /*
    * The two contstructors are for the 2 different graphs that I wanted. One makes a colored graph, one doesn't.
    */
    public LineGraph(String title, String xLabel, String yLabel, double[] x, double[] y, boolean[] exercise, boolean[] assessments){
        super(title, xLabel, yLabel, x, y);
        this.exercise = exercise;
        this.assessments = assessments;
        modified = true;
    }
    @Override
    public void drawGraph(Graphics2D g2){
        //This is for normalizing the dataset
        double min = yData[0];
        double max = yData[0];
        for(double value : yData){
            min = Math.min(min, value);
            max = Math.max(max, value);
        }
        //This is calculating how far the intervals should be for the x-axis
        int xStep = (getChartWidth()) / (xData.length -1);
        for(int i = 0; i < yData.length - 1; i++){
            int x1 = padding + xStep * i;
            int x2 = padding + xStep * (i + 1);
            int y1 = getHeight() - padding - normalize(min, max, yData[i]);
            int y2 = getHeight() - padding - normalize(min, max, yData[i + 1]);
            if(modified){
                //If that specific graph type is chosen, then add colors, else don't
                if(exercise[i] && assessments[i]){
                    g2.setColor(Color.MAGENTA);
                }
                else if(exercise[i] && !assessments[i]){
                    g2.setColor(Color.BLUE);
                }
                else if(!exercise[i] && assessments[i]){
                    g2.setColor(Color.RED);
                }
            }
            g2.fillOval(x1, y1, 8, 8);
            g2.setColor(Color.BLACK);
            g2.drawLine(x1, y1, x2, y2);
        }
        g2.fillOval(padding + xStep * (xData.length - 1), getHeight() - padding - normalize(min, max, yData[yData.length - 1]), 5, 5);
    }
}
