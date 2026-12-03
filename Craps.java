import java.util.Scanner;

public class Craps{
    public static void main(String[] args) {
        // Trisha's Part Here
        Scanner scanner = new Scanner(System.in); // Ira // MASTERY CHECK FOR SCANNER 
        
        // Ask how many players
        System.out.print("How many players?: "); // Ira
        int numberOfPlayers = scanner.nextInt(); // Ira
        
        // players
        System.out.print("Enter player name: "); // Ira
        String playerName = scanner.nextLine(); // Ira
        String roundRollerName = " "; //TRISHA FIX THIS!!

        // Ira's Part Starts Here
        String winner = "";
        int point = 0;

        // TASK 3: first roll to determine the roller
        int die1 = (int)(Math.random()*6) +1; // MASTERY CHECK FOR RANDOM OPERATOR
        int die2 = (int)(Math.random()*6) +1;
        int total = die1 + die2;

        // check if any winner
        if (total == 7 || total == 11){
            winner = "ROLLER";
        } else if (total == 2 || total == 3 || total == 12){
            winner = "CROWD";
        } else{
            point = total;
            System.out.println("The Point is: " + point);
        }

        // TASK 4: Rolling for point
        if (point != 0){
            total = 0; 
            while (total != point && total !=7){
                die1 = (int)(Math.random()*6) +1; // MASTERY CHECK FOR RANDOM OPERATOR
                die2 = (int)(Math.random()*6) +1;
                total = die1 + die2;
                System.out.println(roundRollerName + "rolled " + die1 + " + " + die2 + " = " + total); 
            }
        if (total == point) {
                winner = "ROLLER";
            } else {
                winner = "CROWD";
                System.out.println("7 Out!");
            }
        }
        }
        // TASK 5: Play again?
        System.out.println("Play another round? ");
        String answer = scanner1.nextLine();

        boolean playAgain = false;
        if (answer.length() > 0) {
            String firstLetter = answer.substring(0, 1);   // debugger if they enter yeah or yes or yea or something
            if (firstLetter == "y" || firstLetter == "Y") {
                playAgain = true;
            }
}





    }




    
