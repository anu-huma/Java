import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;


public class StudentInvite {

	public static void main(String args[])
	{
		System.out.println("PT student alumni invite to FB");
		try{
			FileReader file = new FileReader("D:\\Anu\\Official\\PulseTone\\Students Info\\Students-B38.txt");
			try
			{
				BufferedReader br = new BufferedReader(file); 
				String s; 
				while((s = br.readLine()) != null) { 
				System.out.println(s); 
				} 
				file.close();
			}
			catch(IOException ioe)
			{
				System.out.println("IO Exception");
			}
		}
		catch(FileNotFoundException e)
		{
			System.out.println("File not found");
		}
	}
	
}