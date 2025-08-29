import javax.sound.sampled.*;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args){
        //How to PLAY AUDIO with JAVA (.wav, .au, .aiff)

        String filePath = "src/testMusic.wav";
        //create a file object and pass in the filepath
        File file = new File(filePath);

        //putting the player in the try block closees it
        try(Scanner scanner = new Scanner(System.in);
            AudioInputStream audioStream = AudioSystem.getAudioInputStream(file)){
            Clip clip = AudioSystem.getClip();
            clip.open(audioStream);


            String response = "";


            while(!response.equals("Q")){
                System.out.println("P = Play");
                System.out.println("S = Stop");
                System.out.println("R = Reset");
                System.out.println("Q = Quit");
                System.out.print("Enter your choice: ");
                //make the response upper case by using method chaining
                response = scanner.next().toUpperCase();

                switch(response){
                    case "P" -> clip.start();
                    case "S" -> clip.stop();
                    case "R" -> clip.setMicrosecondPosition(0);
                    case "Q" -> clip.close();
                    default -> System.out.println("Invalid Choice");

                }
            }


        }catch(FileNotFoundException e) {
            System.out.println("Could Not locate file");
        }catch (LineUnavailableException e) {
            System.out.println("Unable to access audio resource");
        }catch (UnsupportedAudioFileException e) {
            System.out.println("Audio file is not supported");
        }catch(IOException e){
            System.out.println("Something went wrong");
        }finally{
            System.out.println("Bye!");
        }


    }
}