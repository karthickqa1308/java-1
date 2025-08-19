package practicesession;

public class starleftincreasing {
	
	
	void bank1()
{
	
	int b = 5;
	
	for(int a=1;a<=b;a++)
	{
		
		for(int f=1;f<=a;f++)
		
		{
		System.out.print("*");
		
		}
		
		System.out.println();
		
	}
	
}
		
	
	
	
	void bank2()
	{
		
		
		
		for(int a=1;a<=5;a++)
		{
			
			for(int f=5;f>=a;f--)   // thi
			
			{
			System.out.print("*");
			
			}
			
			System.out.println();
			
		}
		
	}
		
	
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub	

		
		starleftincreasing obj=new starleftincreasing();
		obj.bank1();
		obj.bank2();
		
		
	}

}
