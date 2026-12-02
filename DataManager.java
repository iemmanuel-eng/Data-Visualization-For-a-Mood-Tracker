import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.Scanner;

public class DataManager {
     private Path filePath = Path.of("MoodData.csv");
     final private Scanner scan = new Scanner(System.in);
     public static void main(String[] args) {
          boolean continue = true;
          while(continue){
              System.out.println("Do you want to create a new CSV? Press 1, if you want to create a new addition, press 2, if you want to leave, press 3");
              final Scanner scan = new Scanner(System.in);
              int option = scan.nextInt();
              if(option == 1){
               DataManager data = new DataManager();
               data.createCSV();
              }
              else if(option == 2){
               DataManager data = new DataManager();
               DataEntry entry = new DataEntry();
               data.updateData(entry);
              }
              else if(option == 3){
                  continue = false;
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

}
