import java.util.Scanner;

/**
 * The first problem for the week 9 lab.
 *
 * @author Ben Brunsden bgbrunsd@mtu.edu
 */
public class Problem1 {

    /**
     * Given a word, prints some stats about it.
     *
     * @param input the input word
     */
    public static void wordStats(String input) {
        String suffix = "th";
        for (int i = 0; i < input.length(); i++) {
            if (i % 10 == 0 && i != 10) {
                suffix = "st";
            }
            else if (i % 10 == 1 && i != 11) {
                suffix = "nd";
            }
            else if (i % 10 == 2 && i != 12) {
                suffix = "rd";
            }
            else {
                suffix = "th";
            }
            System.out.printf("The %d%s character that is %f of the way through %s is %c.\n", i+1, suffix, (double) (i+1)/input.length(), input, input.charAt(i));
            
        }
    }
    
    /**
     * The main method for the program.
     *
     * @param args unused optional arguments
     */
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a word: ");
        String word = scanner.next();
        wordStats(word);
        scanner.close();
    }
}
