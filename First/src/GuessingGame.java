import java.util.Random;
import java.util.Scanner;

public class GuessingGame {
	/*Game to guess the number which the computer
	 *  has generated at random. Keep entering a number between
	 *  1 and 1000 until the computer confirms your number to 
	 *  match with the original number.
	 *  
	 *  */
	
	public static void main(String[] args) {
		//Random number generator class utility in Java
		Random rand = new Random();
		
		int numberToGuess = rand.nextInt(1000);
		int numberOfTries = 0;
		Scanner input = new Scanner(System.in);
		int guess;
		boolean win = false; //assignment of value
		
		//Keep asking for input until your guess is right
		while (win == false) // compare whether equal or not
		{
			System.out.println("Enter a number betweeen 1 and 1000:");
			guess = input.nextInt();
			if (guess > 1000)
			{
				System.out.println("You have entered invalid value");
			}
			
			
			numberOfTries++;//numberOfTries = numberOfTries +1;
			if (guess == numberToGuess)
			{
				win = true;
			}
			else if (guess < numberToGuess)
			{
				System.out.println("Your guess is too low. Try again");
			}
			else if (guess > numberToGuess)
			{
				System.out.println("Your guess is too high. Try again");
			}
		}	
		System.out.println("You win !!");
		System.out.println("The number was " + numberToGuess);
		System.out.println("It took you " + numberOfTries + " guesses.");
		
	
	}

}