
import java.util.Scanner;

public class team {
	public static void main (String args[]){
	//String Player1 = scan.next Line()
	System.out.println("Player1: ");
	
	System.out.println("player2: ");
	//Scanner scan = new Scanner(System.in);
	//System.out.println("Input score of players");
	Scanner scan = new Scanner(System.in);
	System.out.println("Enter the score num: " );
	System.out.println("Enter the score num1: ");
	int num = scan.nextInt();
	int num1 = scan.nextInt();
		
	if (num < num1){
		System.out.println("Player2 win the match ");
	} else if (num > num1) {
			System.out.println("Player1 win the match ");
	} else if (num == num1) {
		    System.out.println("match draw ");
	} else {
			System.out.println("Enter score");
	}
	}
}

	

