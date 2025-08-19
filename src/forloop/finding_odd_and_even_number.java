package forloop;

public class finding_odd_and_even_number {
	

	void odd() 
	{
		System.out.println("odd numbers");         //        ignore the step, it is used for spacing purpose only
	for(int a=1;a<=50;a++)
	{
		
		if(a%2==0)
		{
			System.out.print(" ");
		}
		
		else
		{
			System.out.print(a);
		}
	
	}
	
	System.out.println(" ");                                              //ignore the step, it is used for spacing purpose only
	System.out.print("***********************************************************************"); //ignore the step, it is used for spacing purpose only
	}
	
	void even()
	{
		
		System.out.println(" ");                     // ignore the step, it is used for spacing purpose only
		System.out.print("even numbers");            // ignore the step, it is used for spacing purpose only
		System.out.println( " ");                    // ignore the step, it is used for spacing purpose only
		for(int a=1;a<=50;a++)
		{
			if(a%2==0) 
			{
				System.out.print(a+" ");
			}
			
		}
	}
		

	
	public static void main(String[] args) {
		// TODO Auto-generated method stub

		finding_odd_and_even_number obj=new finding_odd_and_even_number ();
		obj.odd();
		obj.even();
		
		
	}

}
