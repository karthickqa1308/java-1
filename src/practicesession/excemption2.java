package practicesession;

public class excemption2 {

	
	void student() {
	
	try {
		
		
		int a =10;
		int b=0;
		int c=a/b;
	
	System.out.println("result ="+c);
	
	}
	

	
	
	
	catch(ArithmeticException e) 
	{
		System.out.println("invalid  data ");
	}
	
	catch(ArrayIndexOutOfBoundsException e)
	
	{
		
		System.out.println("Array");
	}
	
       catch(NullPointerException e) {
		
		
		System.out.println(" null point ");
		
		System.out.println(e .getMessage());
		
		
	}
	
	
	
	catch (Exception e) {
		
		
		System.out.println(" i am exception");
	}
	
	
	
	
	
	
	
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
		excemption2 obj = new excemption2();
		obj.student ();

}
}