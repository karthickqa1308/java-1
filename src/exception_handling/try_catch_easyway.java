package exception_handling;

public class try_catch_easyway 
{
	
	void bus()
	{
		try         
		{
		
			int a=10;
			int b=0;
			System.out.println(a/b);	

		}
		
		catch(Exception red)
		{
			System.out.println(red);
		}
	}
	
	

	public static void main(String[] args)
	{
		try_catch_easyway obj = new try_catch_easyway();
		obj.bus();

	}

}
