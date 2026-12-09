import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.Scanner;
import javax.swing.JFrame;
import java.io.BufferedReader;
import java.util.ArrayList;

public class DataManager {
     private Path filePath = Path.of("MoodData.csv");
     final private Scanner scan = new Scanner(System.in);
     public static void main(String[] args) {
         boolean cont = true;
         final Scanner scan = new Scanner(System.in);
         DataManager data = new DataManager();
         while(cont){
         System.out.println("Do you want to create a new CSV? Press 1, if you want to create a new addition, press 2, if you want to see the data so far, press 3, if you want to leave, press 4");
         int option = scan.nextInt();
         if(option == 1){
          data.createCSV();
         }
         else if(option == 2){
          DataEntry entry = new DataEntry();
          data.updateData(entry);
         }
         else if(option == 3){
             try(BufferedReader reader = Files.newBufferedReader(data.filePath);){
                 ArrayList<Double> mood = new ArrayList<>();
                 ArrayList<Boolean> exercise = new ArrayList<>();
                 ArrayList<Boolean> assessments = new ArrayList<>();
                 ArrayList<Double> freeTime = new ArrayList<>();
                 ArrayList<Double> sleep = new ArrayList<>();
                 String header = reader.readLine();
                 String line = reader.readLine();
                 while( line != null){
                     String[] values = line.split(",");
                     mood.add(Double.parseDouble(values[5]));
                     exercise.add(Boolean.parseBoolean(values[2]));
                     assessments.add(Boolean.parseBoolean(values[3]));
                     freeTime.add(Double.parseDouble(values[4]));
                     sleep.add(Double.parseDouble(values[1]));
                     line = reader.readLine();
                    }
                 double[] moodArray = mood.stream().mapToDouble(Double::doubleValue).toArray();
                 double[] freeTimeArray = freeTime.stream().mapToDouble(Double::doubleValue).toArray();
                 double[] sleepArray = sleep.stream().mapToDouble(Double::doubleValue).toArray();
                 double[] time = {1,2,3,4,5,6,7,8,9,10,11,12,13,14};
                 boolean[] exerciseArray = new boolean[exercise.size()];
                 for(int i = 0; i < exercise.size(); i++){
                    exerciseArray[i] = exercise.get(i);
                    }
                 boolean[] assessmentArray = new boolean[assessments.size()];
                 for(int i = 0; i < assessments.size(); i++){
                    assessmentArray[i] = assessments.get(i);
                 }
                 System.out.println("If you want to see mood x time press 1, if you want to see mood x time with modifications press 2, if you want to see sleep x sleep, press 3");
                 int option2 =  scan.nextInt();
                 String emptyLine = scan.nextLine();
                 if(option2 == 1){
                     data.createGUI("Mood Over Time", "Time", "Mood", time, moodArray);
                     continue;
                 }
                 if(option2 == 2){
                     data.createGUI("Mood Over Time Modified", "Time", "Mood", time, moodArray, exerciseArray, assessmentArray);
                     continue;
                    }
                 if(option2 == 3){
                     data.createGUI("Sleep Over Mood", "Mood", "Sleep", moodArray, sleepArray, true);
                     continue;
                    }
                }catch(IOException e){
                    System.out.println("There's an error with the file.");
            }
         }
        }
    }
     public void createCSV(){
          Path path = Path.of("MoodData.csv");
          if(Files.exists(path)){
               System.out.println("File exists. Setting active file to \"MoodData.csv\"");
               setFilePath(path);
          }
          if(!Files.exists(path)){
               try {
                   Files.createFile(path);
                   setFilePath(path);
               } catch (IOException e) {
                    System.out.println("Error occured, cannot create file due to exception: " + e);
                    return;
               }
               try(BufferedWriter writer = Files.newBufferedWriter(filePath, StandardOpenOption.CREATE, StandardOpenOption.APPEND);) {
                    String header = "Date,HoursOfSleep,Exercise,Assessments,HoursOfFreeTime,Mood";
                    writer.write(header);
                    writer.newLine();
               } catch (IOException e) {
                    System.out.println("Couldn't write to the file because of this error: " + e);
               }
          }
     }
     public Path getFilePath(){
          return filePath;
     }
     public void setFilePath(String newPath){
          filePath = Path.of(newPath);
     }
     public void setFilePath(Path newPath){
          filePath = newPath;
     }
     public void updateData(DataEntry data){
          System.out.println("This is the string to be appended: " + data.returnDataEntryString());
          System.out.println("Is this the string you want? y/n");
          String yesOrNo = scan.nextLine();
          if(yesOrNo.contains("N") || yesOrNo.contains("n")){
               return;
          }
          if(yesOrNo.contains("Y") || yesOrNo.contains("y")){
               try(BufferedWriter writer = Files.newBufferedWriter(filePath, StandardOpenOption.CREATE, StandardOpenOption.APPEND);) {
                    writer.write(data.returnDataEntryString());
                    writer.newLine();
                    System.out.println("File updated");
          } catch (IOException e) {
               System.out.println("Couldn't write to the file because of this error: " + e);
          }
          }
     }
     public void createGUI(String title, String xLabel, String yLabel, double[] xData, double[] yData){
         JFrame frame = new JFrame("Data Visualization");
         frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
         frame.setSize(900, 800);
         frame.setLocationRelativeTo(null);
         frame.add(new LineGraph(title, xLabel, yLabel, xData, yData));
         frame.setVisible(true);
    }
    public void createGUI(String title, String xLabel, String yLabel, double[] xData, double[] yData, boolean[] exercise, boolean[] assessment){
         JFrame frame = new JFrame("Data Visualization");
         frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
         frame.setSize(900, 800);
         frame.setLocationRelativeTo(null);
         frame.add(new LineGraph(title, xLabel, yLabel, xData, yData, exercise, assessment));
         frame.setVisible(true);
    }
    public void createGUI(String title, String xLabel, String yLabel, double[] xData, double[] yData, boolean scatterplot){
         JFrame frame = new JFrame("Data Visualization");
         frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
         frame.setSize(900, 800);
         frame.setLocationRelativeTo(null);
         frame.add(new ScatterPlot(title, xLabel, yLabel, xData, yData));
         frame.setVisible(true);
    }

}
