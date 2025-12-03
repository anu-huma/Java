import java.util.Scanner;

public class Mileage {

	public static void main(String[] args) {

			//To read input from user
			Scanner scan = new Scanner(System.in);
					
			System.out.print("Please enter the start km reading of your trip :");
			int startKm = scan.nextInt();

			System.out.print("Please enter the end km reading of your trip :"); 
			int endKm = scan.nextInt();
			
			System.out.print("Please enter the petrol usage :"); 
			int petrol = scan.nextInt();
			
			System.out.print("Your car's mileage is :");
			System.out.print((endKm-startKm)/petrol);
			System.out.print(" kmpl");
		} // end of main	
	} // end of class
