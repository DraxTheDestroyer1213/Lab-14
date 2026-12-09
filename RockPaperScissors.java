import java.util.Scanner;

/**
 * Class description.
 *
 * @author labmate1 <labmate1@mtu.edu>
 * @author labmate2 <labmate2@mtu.edu>
 * @date 11/11/2026
 */
public class RockPaperScissors {

    /**
     * Method description.
     *
     * @return returnvalue description.
     * @param input
     */
    public boolean rockPaperScissors(String input) {
        Boolean Result = true;        
        String attack = input;
        double random = Math.random()*3;
        int n;
        if (random<1) {
            n=0;
        }
        else if (random<2) {
            n=1;
        }
        else {
            n=2;
        }
        String[] enemyAction = {"rock", "paper", "scissors"};
        String enemyAttack = enemyAction[n];
        if (attack.equals("rock") && enemyAttack.equals("paper")) {
            System.out.println("I chose Paper.");
            System.out.println("You lost.");
            Result = true;
        }
        else if (attack.equals("paper") && enemyAttack.equals("scissors")) {
            System.out.println("I chose Scissors.");
            System.out.println("You lost.");
            Result = true;
        }
        else if (attack.equals("scissors") && enemyAttack.equals("rock")) {
            System.out.println("I chose Rock.");              
            System.out.println("You lost.");
            Result = true;
        }
        else if (attack.equals(enemyAttack)) {
            System.out.println("We tied!");
            Result = false;
        }
        else {
            System.out.printf("I chose %s.\n", enemyAttack);              
            System.out.println("You win!");
            Result = true;
        }        
        return Result;  
    }
    
    /**
     * Method description.
     *
     * @param args parameter description.
     */
    public static void main(String[] args) {
        RockPaperScissors runner = new RockPaperScissors();
        Scanner scanner = new Scanner(System.in);
        System.out.print("Rock, paper, scissors, shoot!");
        String word = scanner.next();
        while (runner.rockPaperScissors(word) == false) {
            System.out.print("Rock, paper, scissors, shoot!");
            word = scanner.next();
        }    
    }
}