import java.util.Scanner;

public class Guess {
    public static void guessingNumberGame()
    {
    Scanner sc = new Scanner(System.in);

    //Generate a random number between 1 and 100
    int number = 1 + (int)(100*Math.random());

    //number of attempts
    int k=5;

    System.out.println("A number is chosen between 1 and 100.");
    System.out.println("You have " + k + " attempts to guess the correct number.");

    //loop for K attempts
    for (int i=0; i<k; i++) {
        System.out.println("Enter your guess: ");
        int guess = sc.nextInt();

        //Check conditions
        if (guess == number) {
            System.out.println("Congratulations! You guessed the correct number.");
            sc.close();

            //Exit function if guessed correctly
            return;
        } else if (guess < number) {
            System.out.println("The number is greater than" + guess);

        } else {
            System.out.println("The number is less than " + guess);
        }
    }
        //if the user runs out of attempts
        System.out.println("You have exhausted all attempts.The correct number was:" +
                number);
        sc.close();
    }
    public static void main(String[] args){
        guessingNumberGame();
    }
}
