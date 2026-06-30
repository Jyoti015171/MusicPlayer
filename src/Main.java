package src;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Scanner;
import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.UnsupportedAudioFileException;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;
import javax.sound.sampled.LineUnavailableException;

public class Main {
    public static void main(String[] args) {

        String filePath = "//Users//jyotigurung//Documents//music player//src//Shoreline 【Free Download】.wav";
        File file = new File(filePath);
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
            response = scanner.next().toUpperCase();

            switch(response){
                case ("P"):
                    clip.start();
                    break;
                case ("S"):
                    clip.stop();
                    break;
                case ("R"):
                    clip.setMicrosecondPosition(0);
                    break;
                case ("Q"):
                    clip.close();
                    break;
                default:
                    System.out.println("Not a valid response");
            }
        }
        }
        catch(FileNotFoundException e){
            System.out.println("The specified audio file was not found: " + e.getMessage());
        }
        catch(UnsupportedAudioFileException e){
            System.out.println("The specified audio file is not supported: " + e.getMessage());
        }
        catch(LineUnavailableException e){
            System.out.println("Audio line for playing back is unavailable: " + e.getMessage());
        }
        catch(IOException e){
            System.out.println("An error occurred while trying to access the file: " + e.getMessage());
        }
        finally{
            System.out.println("Execution completed.");
            
        }
    }
}
