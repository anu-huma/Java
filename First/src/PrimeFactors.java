//package pulsetone;

import java.util.Scanner;

public class PrimeFactors {
	public static void main(String[] args)
{
		int n;
		//int numToPrint;
		//For capturing the value of n
		Scanner scanner = new Scanner(System.in);
		System.out.println("Enter the number:");
		//The entered value is stored in the var n
		n = scanner.nextInt();
		System.out.println("The prime factors are:");
		for ( int i = 1 ; i <n ; i++ )
		{
			if ( n%i == 0 )
			{
				for ( int j = 1 ; j <=i; j++ )
				{
					if ( i%j == 0 )
					{
						//numToPrint = i;
						if(i == j)
							System.out.println(i);
						//numToPrint = 0;
					}
				}
			}
		}
}
}