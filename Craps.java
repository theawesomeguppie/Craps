import java.util.Scanner;

public class JavaCraps {
    public static void main(String[] args) {
        
        // TODO 1: Object Creation 
        // Instantiate a new Scanner object named 'input' to read from System.in
        //Trisha
        Scanner input = new Scanner(System.in);
        
        boolean keepPlaying = true;
        System.out.println("🎲 Welcome to Street Craps! 🎲");
        
        //Trisha
        int PlayerMoney = 100;
        int ComputerMoney = 100;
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

        // Main game loop
        while (keepPlaying) {
            System.out.println("\n--- NEW ROUND ---");
            System.out.println("Press Enter to start...");
            input.nextLine();

            System.out.println("You: $" + PlayerMoney);
            System.out.println("Computer: $" + ComputerMoney);

            //Trisha
            int PlayerDiceTotal = 0;
            int ComputerDiceTotal = 0;
            
            // TODO 2: Static Math Class
            // Use Math.random() to simulate rolling two 6-sided dice.
            // Remember Math.random() returns a double from 0.0 to 0.999... 
            // You must cast it to an (int) and shift the range to 1-6.
            //Trisha - & Demorgan's Law
            while (!(PlayerDiceTotal > ComputerDiceTotal || ComputerDiceTotal>PlayerDiceTotal)){
                int PlayerDice1 = (int)(Math.random()*6)+1;
                int PlayerDice2 = (int)(Math.random()*6)+1;
                int ComputerDice1 = (int)(Math.random()*6)+1;
                int ComputerDice2 = (int)(Math.random()*6)+1;
                PlayerDiceTotal = PlayerDice1 + PlayerDice2;
                ComputerDiceTotal = ComputerDice1 + ComputerDice2;
                System.out.println("Your roll total:" + PlayerDiceTotal);
                System.out.println("Computer roll total:" + ComputerDiceTotal);
                if (PlayerDiceTotal == ComputerDiceTotal){
                    System.out.println("Tie. Roll again.");
                }
            }
            
            //Trisha
            String Roller = "Computer";
            String Crowd = "You";
            if (PlayerDiceTotal>ComputerDiceTotal){
                Roller = "You";
                Crowd = "Computer";
            }
            System.out.println("Roller:" + Roller);
            System.out.println("Crowd:" + Crowd);

            //Trisha - &DeMorgan's law
            int Bet = 0;
            int Pot = 0;
            if (Roller.equals("You")){
                while (Bet<=0 || Bet>PlayerMoney || Bet>ComputerMoney){
                    System.out.println("Bet: $")
                }

            }
            
            int comeOutRoll = 7;
            System.out.println("You rolled a " + comeOutRoll);
            
            // TODO 3: If / Else If Statements
            // Write the logic to check for a Pass (7 or 11) or a Crap (2, 3, or 12)
            if (comeOutRoll == 7 || comeOutRoll == 11) {
                System.out.println("Pass! You win the come out roll!");
            } 
            else if (comeOutRoll == 2 || comeOutRoll == 3 || comeOutRoll == 12) {
                System.out.println("Craps! You lose.");
            } 
            else {
                // If it's not a win or loss, it becomes the Point
                int point = comeOutRoll;
                System.out.println("The Point is now: " + point);
                
                int currentRoll = 0;
                
                // TODO 4: De Morgan's Law
                // Write a while loop condition that continues rolling as long as:
                // currentRoll is NOT the point AND currentRoll is NOT 7.
                // HINT: Use De Morgan's Law format: !(a || b) instead of (!a && !b)
                boolean dcondition = ??;//Treat this as an if statement
                while (dcondition) {
                    System.out.println("Press Enter to roll for the point...");
                    input.nextLine(); 
                    
                    die1 = (int)(Math.random() * 6) + 1;
                    die2 = (int)(Math.random() * 6) + 1;
                    currentRoll = die1 + die2;
                    
                    System.out.println("You rolled a " + currentRoll);
                }
                
                // Check why the loop stopped to determine win or loss
                if (currentRoll == point) {
                    System.out.println("You hit the point! You win!");
                } else {
                    System.out.println("7 Out! You lose.");
                }
            }
            
            System.out.print("\nDo you want to play again? (yes/no): ");
            String response = input.nextLine();
            
            // TODO 5: String .equals() method
            // We cannot use == to compare Strings in Java because they are Objects.
            // Update the condition below to check if 'response' equals "yes".
            if (missingSomthinghere) {
                keepPlaying = true;
            } else {
                keepPlaying = false;
                System.out.println("Thanks for playing!");
            }
        }
        
        input.close();
    }
}




    
