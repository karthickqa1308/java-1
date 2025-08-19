package forloop;

public class rightside_increasing_decreasing {

	
	void right_increasing() {
		
		for(int a=1;a<=5;a++)
		{
			for(int b=a;b<=5;b++)   //(a to 5) means=> first row  output is 5 space ,second row output is 4 space
				
			{
				System.out.print(" ");   // i) should provide "space" 
                                        // ii) avoid pint (ln) in this statement
			}
			
			for(int c=1;c<=a;c++)
			{
			System.out.print("*"); //(1 to a) means=> first row  output is 1 star ,second row output is 2 star
			
			}
			System.out.println();
		}
		
	}
	
	void right_decresing()
	{
		for (int a=1;a<=5;a++) //row 1 to 5 increament
		{
			
		
		for (int b=1;b<=a;b++) //  (1 to a) means=> first row  output is 1 space ,second row output is 2 space
			                     // 
			
		{
			System.out.print(" "); // i) should provide "space" 
			                       // ii) avoid pint (ln) in this statement
		}
		
		for(int c=a;c<=5;c++)      //(a to 5) means=> first row  output is 5 star ,second row output is 4 star
		{
			System.out.print("*");
		}
		System.out.println();
		}
	}
	
	
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub

		rightside_increasing_decreasing obj=new rightside_increasing_decreasing();
		
		
	    obj.right_increasing();
		obj.right_decresing();
		
	}

}
