import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class Driver {

    static boolean playStatus = true;
    static boolean loop = false;
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        DrumFacade drumFacade = DrumFacade.getInstance();

        File design = new File("design.txt");
        try {
            Scanner print = new Scanner(design);
            while (print.hasNextLine())
            {
                String line = print.nextLine();
                System.out.println(line);
            }
            print.close();
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        }

        outerLoop:
        while (playStatus) {
            System.out.println('\n' + "Welcome to the Drum Hero!");
            System.out.println("Press 'a' to play the Bass Drum");
            System.out.println("Press 's' to play the Snare Drum");
            System.out.println("Press 'd' to play the Hi-hat.");
            System.out.println("Press 'q' to quit the game");
            System.out.print('\n' + "Type here to enter a sequence you'd like to play: ");
            String input = scanner.nextLine().toLowerCase();
            for (char c : input.toCharArray()) {
                if (c == 'q')
                {
                    System.out.println('\n' + "Thank you for playing!" + '\n');
                    System.exit(0);
                }
                else if (c != 'a' && c != 's' && c != 'd') {
                    System.out.println("\n\n" + "- - - - - - - - - - - - - ");
                    System.out.println("\nInvalid input: " + c + "\nPlease try again");
                    System.out.println("\n" + "- - - - - - - - - - - - - ");
                    continue outerLoop;
                }
            }
            System.out.println('\n' + "Enter the tempo (40 - 200 beats per minute): ");
            String tempo = scanner.nextLine();
            int bpm = checkValidTempo(tempo);
            if (bpm == -1)
            {
                continue;
            }
            System.out.println('\n' + "Enter 'yes' to loop the sequence, everything else will just play it once");
            System.out.println("Enter 'q' to stop the loop at any time");
            String yes = scanner.nextLine();
            if (yes.equals("yes"))
            {
                loop = true;
            }
            drumFacade.playDrums(input, bpm, loop);
            System.out.println();
        }
        scanner.close();   
    }

    private static int checkValidTempo(String tempo) {
        int number;
        try {
            number = Integer.parseInt(tempo);
        } catch (NumberFormatException ex) {
            number = -1;
        }
        if (number >= 40 && number <= 200) {
            return number;
        } else {
            System.out.println("\n\n" + "- - - - - - - - - - - - - ");
            System.out.println("\n\nInvalid tempo: " + tempo + "\nPlease try again");
            System.out.println("\n" + "- - - - - - - - - - - - - ");
            return -1;
        }
    } 
}