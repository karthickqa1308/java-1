package forloop;

public class prymidpattern {
	
	
	
	void prymid()
	{
		
		for (int a=1;a<=5;a++)
		{
			
			
			
			
			for(int b=a;b<=5;b++)
			{
				System.out.print(" ");	
			}
			
			
			for(int c=1;c<=a;c++)
			{
				System.out.print("*");	
			}
			
			for(int d=1;d<=a;d++)
			{
				System.out.print("*");
			}
			
			System.out.println( );
		}
		
		
	}
	
	
	
	void dimond() {
		
		for (int a=1;a<=5;a++)
		{
			
			
			for(int b=1;b<=a;b++)
			{
				System.out.print(" ");	
			}	
			
			for(int c=a;c<=5;c++)
			{
				System.out.print("*");	
			}
			
			for(int d=a;d<=5;d++)
			{
				System.out.print("*");
			}
			
			System.out.println( );
		
		}
		
	}
	

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		prymidpattern obj=new prymidpattern();
		obj.prymid();
		obj.dimond();
		
		
		
		
		
	}

}
