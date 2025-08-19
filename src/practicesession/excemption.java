package practicesession;

public class excemption {
	
	
	void student() {
		

		// example 1 ArithmeticException 
		
		/*try {
		
			
			int a =10;
			int b=5;
			int c=a/b;
		
		
		
		System.out.println("result ="+c);
		
		
		}
		
		catch(ArithmeticException e) 
		{
			
			
			System.out.println("invalid  data ");
			
		}*/
		
//---------------------------------------------------------------------------------------------------------------------------------------		-----------------------------------------------------------------------------------------------------------------------------//		
		
		
// example 2	ArrayIndexOutOfBoundsException
		
		
		/*try{
			
		
		
		int [] rollno= new int[3];
		
		 rollno[0]=01;
		 rollno[1]=02;
		 rollno[2]=03;
		 rollno[3]=04;
		 
		 
			
		System.out.println(rollno[3]);
		
		}
		
		catch(ArrayIndexOutOfBoundsException e)
		
		{
			
			
			
			System.out.println("Array");
			
			
		}*/
		
//---------------------------------------------------------------------------------------------------------------------------------------
		
		
// example 3 null pointer excemption
		
	/*try {
		
		String obj =null;
		
		System.out.println(obj.length());
		
	}
	
	catch(NullPointerException e) {
		
		
		System.out.println(" null point ");
		
		System.out.println(e .getMessage());
		
		
	}*/
		
		
		
		
		
		
		
		
	}
	
	
	
	
	

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
		excemption obj = new excemption();
		obj.student ();
		
	}

}
