package exception_handling;

public class finally_using {

	void key()
	{
		try         // try block must be executed first then only able to create the finally block
		{
			
			
		int a=10;
		int b=0;
		System.out.println(a/b);	
	
		}
		
		
		catch(NullPointerException exp)     // catch block is pass or fail no matter , but finally will executed .
		{
		 
			  System.out.println("null pointer exception");
		 }
		
	finally    //  it will be executed in out put
	{
		
		System.out.println("what ever it take i will present");
		
	}
	
	
	
	
	}
	
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		finally_using obj =new finally_using();
		obj.key();
		
	}

}
