import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;

public class Main {
    public static void main(String[] args){

        //How to write a file using Java(4 popular options)

        //FileWriter = Good for small or medium-sized text files
        // BufferedWriter = Better Performance for large amounts of text
        //PrintWriter = Best for structured data, like reports or logs
        //FileOutputStream = Best for binary files (e.g., images audio files)

        //Filewriter

        String filepath = "/Users/kianooshnooshiDesktop/test.txt";
        // """ using triple quotes are used for multi line strings
        String textContent = """
                Roses are Red
                Violets are Blue
                """;

        try(FileWriter writer = new FileWriter(filepath)){
            //if we want to write to a specific folder, desktop f.e., we have to do something like "C:\\Users\\HP\\Desktop\\test.txt"
            //use \\ because \ is an escape sequence in java
            writer.write(textContent);
            System.out.println("File has been written");
        }catch(FileNotFoundException e){
            System.out.println("Could not locate file location");
        }
        catch(IOException e){
            System.out.println("Could not write file");
        }




    }
}