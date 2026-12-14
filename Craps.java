import java.util.Scanner;

public class Craps{
    public static void main(String[] args) {
        // Trisha's Part Here
        Scanner scanner = new Scanner(System.in); // Ira: MASTERY CHECK FOR SCANNER

        // players
        System.out.print("Enter player name: "); // Ira
        String playerName = scanner.nextLine(); // Ira: MASTERY CHECK FOR INSTANCE: nextLine() is called on the scanner object
        if (playerName.length() > 0) {
            String firstInitial = playerName.substring(0, 1); // Ira: MASTERY CHECK FOR SUBSTRING
            String restOfName = playerName.substring(1); // IraL MASTERY CHECK FOR SUBSTRING WITH NO END INDEX
            playerName = firstInitial.toUpperCase() + restOfName; // Ira: MASTERY CHECK FOR JOINING SUBSTRINGS
        } else{
            playerName = "Player";
        }

        int playerMoney = 100;
        int computerMoney = 100;
        boolean playAgain = true;

        while (playAgain){
            System.out.println("\n--- NEW ROUND ---");
            System.out.println("Press Enter to start...");
            scanner.nextLine();

            System.out.println(playerName + ": $"+ playerMoney);
            System.out.println("Computer: $" + computerMoney);

            int playerDiceTotal = 0;
            int computerDiceTotal = 0;
            while (!(playerDiceTotal > computerDiceTotal || computerDiceTotal>playerDiceTotal)){
                int playerDice1 = (int)(Math.random()*6)+1;
                int playerDice2 = (int)(Math.random()*6)+1;
                int computerDice1 = (int)(Math.random()*6)+1;
                int computerDice2 = (int)(Math.random()*6)+1;
                playerDiceTotal = playerDice1 + playerDice2;
                computerDiceTotal = computerDice1+computerDice2;
                System.out.println("You rolled " + playerDice1 + " + " + playerDice2 + " = " + playerDiceTotal);
                System.out.println("Computer rolled " + computerDice1 + " + " + computerDice2 + " = "+ computerDiceTotal);
                if (playerDiceTotal == computerDiceTotal){
                    System.out.println("Tie. Roll again.");
                }
            }

            String roundRollerName = "Computer"; //TRISHA FIX THIS!!
            String crowdName = playerName;
            if (playerDiceTotal > computerDiceTotal) {
                roundRollerName = playerName;
                crowdName = "Computer";
            }
            System.out.println("Roller: " + roundRollerName);
            System.out.println("Crowd: "+ crowdName);

            int maxBet = playerMoney;
            if (computerMoney < maxBet){
                maxBet = computerMoney;
            }
            int bet = 0;
            if (roundRollerName.equals(playerName)){
                while (bet <= 0 || bet > maxBet){
                    System.out.print("Bet (1 - " + maxBet + "): $");
                    bet = scanner.nextInt();
                    scanner.nextLine();
                }
            } else {
                bet = (int)(Math.random()*maxBet)+1;
                System.out.println("Computer bets: $" + bet);
            }
            playerMoney = playerMoney - bet;
            computerMoney = computerMoney - bet;
            int pot = bet*2;
            System.out.println("Pot: $" + pot);

            // ira's part starts here
            String winner = "";
            int point = 0;

            // TASK 3: first roll to determine the roller
            int die1 = (int)(Math.random()*6) +1; // Ira: MASTERY CHECK FOR RANDOM OPERATOR
            int die2 = (int)(Math.random()*6) +1; // Ira: MASTERY CHECK FOR STATIC
            int total = die1 + die2;
            System.out.println(roundRollerName + " rolled " + die1 + " + " + die2 + " = " + total);

            // check if any winner
            if (total == 7 || total == 11){
                winner = "ROLLER";
            } else if (total == 2 || total == 3 || total == 12){
                winner = "CROWD";
            } else if (!(total == 7 || total == 11 || total == 2 || total == 3 || total == 12)){
                point = total;
                System.out.println("The Point is: " + point);
            }

            // TASK 4: rolling for point
            if (point != 0){
                total = 0;
                while (!(total == point || total == 7)){
                    System.out.println("Point is " + point + ". " + roundRollerName + " rolls...");
                    die1 = (int)(Math.random()*6) +1; // Ira: MASTERY CHECK FOR RANDOM OPERATOR
                    die2 = (int)(Math.random()*6) +1;
                    total = die1 + die2;
                    System.out.println(roundRollerName + " rolled " + die1 + " + " + die2 + " = " + total);
                    if (total != point && total != 7){
                        System.out.println("Roll again.");
                    }
                }
                if (total == point) {
                    winner = "ROLLER";
                    System.out.println("Hit the Point!");
                } else {
                    winner = "CROWD";
                    System.out.println("7 Out!");
                }
            }

            String winnerName = roundRollerName;
            if (winner.equals("CROWD")){
                winnerName = crowdName;
            }
            System.out.println("Winner: " + winner + " (" + winnerName + ")");

            int crowdSize = 1;
            if (winner.equals("ROLLER")){
                if (roundRollerName.equals(playerName)){
                    playerMoney = playerMoney + pot;
                } else {
                    computerMoney = computerMoney + pot;
                }
            } else {
                int share = bet / crowdSize;
                int leftover = bet % crowdSize;
                if (crowdName.equals(playerName)) {
                    playerMoney = playerMoney + bet + share;
                    computerMoney = computerMoney + leftover;
                } else{
                    computerMoney = computerMoney + bet + share;
                    playerMoney = playerMoney + leftover;
                }
            }
            System.out.println(playerName + ": $" + playerMoney);
            System.out.println("Computer: $"+computerMoney);

            if (playerMoney <= 0){
                System.out.println(playerName + " has no money left and is out!");
                System.out.println("Game over! Computer wins the game!");
                playAgain = false;
            } else if (computerMoney <= 0){
                System.out.println("Computer has no money left and is out!");
                System.out.println("Game over! " + playerName + " wins the game!");
                playAgain = false;
            } else {
                // TASK 5: Play again?
                System.out.println("Play another round? ");
                String answer = scanner.nextLine();

                playAgain = false;
                if (answer.length() > 0) {
                    String firstLetter = answer.substring(0, 1);   // debugger if they enter yeah or yes or yea or something
                    if (firstLetter.equals("y") || firstLetter.equals("Y")) {
                        playAgain = true;
                    }
                }
            }
        }

        System.out.println("Thanks for playing!");
        scanner.close();
    }
}
