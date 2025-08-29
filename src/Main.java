import java.io.*;


public class Main {
    public static void main(String[] args){

        //How to read a file using Java(3 popular options)

        //BufferedReader + FileReader: Best for reading text files line-by-line
        //FileInputStream: Best for binary files (e.g., images, audio files)
        //RandomAccessFile: Best for read/write specific portions of a large file

        String filePath = "/Users/kianooshnooshi/Desktop/test.txt";

        //cant create a new buffered reader without passing through a rea der

        try(BufferedReader reader = new BufferedReader(new FileReader(filePath))){
            System.out.println("That file exists\n");
            String line;
            while((line = reader.readLine()) != null){
                System.out.println(line);
            }
        }catch(FileNotFoundException e){
            System.out.println("Could not locate file");
        } catch(IOException e){
            System.out.println("Something went wrong");
        }



    }
}