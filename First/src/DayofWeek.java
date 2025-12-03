import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

public class DayofWeek
 {

	public static void main(String[] args)
	{
		String dateInput ;
		System.out.println("Enter your date of birth in YYYYMMDD format");
		Scanner in = new Scanner(System.in);
 		dateInput = in.nextLine();
		System.out.println("You entered : " + dateInput);
		
		//DateTimeFormatter formatter = DateTimeFormatter.ofPattern("ddMMYY");
		LocalDate birthDate = LocalDate.parse(dateInput,DateTimeFormatter.BASIC_ISO_DATE);
		
		java.time.DayOfWeek dayOfWeek = birthDate.getDayOfWeek();
		System.out.println(birthDate + " was a " + dayOfWeek);
		
	}
 }
		