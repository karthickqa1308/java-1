package exception_handling;

public class single_try_multi_catch {
	
	void bus()
	{
		
	try	                           // in try block what ever  programme we can entered example:- arithemetic, array index, null length.
	{
		int value []= new int[5];
		value[0]=10;
		value[1]=20;
		value[2]=30;
		value[3]=40;
		value[4]=50;
		
		System.out.println(value[7]);

	}
	
	
	
	
	
	catch(ArithmeticException exp)     // if entred programme number is divisible by "0" means it shows "arthematic exception"
	{
		System.out.println("arthematic exception");
	}
	
	
	catch(ArrayIndexOutOfBoundsException exp)   // if entred programme wrong array value index means it shows "array index boundery exception"
	{
		System.out.println("array index boundery exception");
	}
	
	
	
	catch(NullPointerException exp)     // if entred programme find the length for null value means it shows "null pointer exception"
	{
		 System.out.println("null pointer exception");
	} 
	
	
	
	
	/*catch (Exception exp)         //  i) if we decleared like this means, it will act as a multi catch
	                              // ii) what ever programme we can enter in try block 
	{
		
		System.out.println(exp);
	}*/
	
	
	
	}
	
	
	
	
	

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		single_try_multi_catch obj =new single_try_multi_catch ();
		obj.bus();
		
		
	}

}
