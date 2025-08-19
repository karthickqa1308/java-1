package checked_exception;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;

public class example_checked_exception {

	public static void main(String[] args) 
	{
		
		try {
            
            File obj = new File("file path need to enter .txt");
            FileReader reader = new FileReader(obj);

            System.out.println("File opened successfully.");
            
        } 
		catch (FileNotFoundException e) 
		{
            System.out.println("Error: File not found");
        }
	}

}
