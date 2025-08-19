package forloop;

public class one_two_three 
{
	
	void number()
	{
	
		
	for(int a=1;a<=5;a++)
	{
		
		for (int b=1;b<=a;b++) {
		
			System.out.print(a);
		}
		System.out.println();
	}
	}

	
	
	void number2()
	{
		
		
		for(int a=1;a<=5;a++)
		{
			
			for (int b=1;b<=a;b++) {
			
				System.out.print(b);
			}
			System.out.println();
		}
	}
	
	
	
	
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub

		one_two_three obj=new one_two_three();
		obj.number();
		obj.number2();
		
		
	}

}
