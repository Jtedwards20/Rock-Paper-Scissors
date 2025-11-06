//Jeffrey Edwards
//Importing java utility class for features such as scan and random
import java.util.*;

public class RockPaperScissors {
    public static void main(String[] args) {
        //Object creation
        Scanner scan = new Scanner(System.in);
        Random NPC = new Random();
        //Variable creation
        String Name;
        int NPCW;
        String Weapon = "";
        String EWeapon = "";
        int Pwins = 0;
        int Ploses = 0;
        int Draw = 0;
        String playAgain = "yes";

        //Prompt for name
        System.out.println("Enter your name: ");
        Name = scan.nextLine();

        // Game and game parameters
        System.out.println("The game; Rock, Paper, Scissors. The players will square off until you are bored.");
        //Need to use while loops to force player to pick option
        do {
            while (Weapon.isEmpty()) {
                //Player chooses weapon
                System.out.println("Rock, Paper or Scissors?");
                Weapon = scan.nextLine();

                //If statement practice
                if (Weapon.equalsIgnoreCase("SCISSORS")) {
                    System.out.println("You chose " + Weapon);
                } else if (Weapon.equalsIgnoreCase("ROCK")) {
                    System.out.println("You chose " + Weapon);
                } else if (Weapon.equalsIgnoreCase("PAPER")) {
                    System.out.println("You chose " + Weapon);
                } else {
                    System.out.println("That is not an option.");
                    Weapon = "";
                }

            }
            //NPC chooses weapon based off number generated.
            NPCW = NPC.nextInt(3) + 1;
            if (NPCW == 1) {
                EWeapon = "Scissors";
            } else if (NPCW == 2) {
                EWeapon = "Rock";
            } else {
                EWeapon = "Paper";
            }
            //What weapon did the NPC choose?
            System.out.println("Your enemy has chosen.... " + EWeapon);

            //Scenarios for winning losing and tie in game.
            if (Weapon.equalsIgnoreCase(EWeapon)) {
                System.out.println("DRAW!");
                Draw++;
            } else if (Weapon.equalsIgnoreCase("rock") && EWeapon.equalsIgnoreCase("scissors")) {
                System.out.println("YOU WIN!");
                Pwins++;
            } else if (Weapon.equalsIgnoreCase("scissors") && EWeapon.equalsIgnoreCase("paper")) {
                System.out.println("YOU WIN!");
                Pwins++;
            } else if (Weapon.equalsIgnoreCase("paper") && EWeapon.equalsIgnoreCase("rock")) {
                System.out.println("YOU WIN!");
                Pwins++;
            } else if (Weapon.equalsIgnoreCase("scissors") && EWeapon.equalsIgnoreCase("rock")) {
                System.out.println("YOU LOST!");
                Ploses++;
            } else if (Weapon.equalsIgnoreCase("paper") && EWeapon.equalsIgnoreCase("scissors")) {
                System.out.println("YOU LOST!");
                Ploses++;
            } else if (Weapon.equalsIgnoreCase("rock") && EWeapon.equalsIgnoreCase("paper")) {
                System.out.println("YOU LOST!");
                Ploses++;
            } else {
                System.out.println("Something is wrong.");
            }
            //Show the current score.
            System.out.println("The current score is \n" + Name + ": " + Pwins + "\n" + "NPC: " + Ploses);
            Weapon = "";

            System.out.println("Would you like to play again? \nyes? \nno?");
            playAgain = scan.nextLine();
            }
        while(Objects.equals(playAgain, "yes"));
        System.out.println("Player wins: " + Pwins + "\nPlayer loses: " + Ploses + "\nDraws: " + Draw);
    }
}