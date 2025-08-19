package forloop;

public class leftside_increasing_and_decreasing {

	
	void leftincreasing()
	{
		for(int a=1;a<=5;a++)  
		{
			
	      for(int b=1;b<=a;b++)
	      {
	    	  System.out.print("*");
	      }
			
             System.out.println();						
		}
			
	}
	
	/*void leftdecresing()
	{
		for(int a=1;a<=5;a++)
		{
			for(int b=a;b<=5;b++)
			{
				System.out.print("*");  //do not use ln in this process because curser in this line only
			}
			
			System.out.println();
		}
				
	}*/
		
	public static void main(String[] args) {
		// TODO Auto-generated method stub

		leftside_increasing_and_decreasing obj=new leftside_increasing_and_decreasing();
		obj.leftincreasing();
		//obj.leftdecresing();
		
		
		
	}

}
