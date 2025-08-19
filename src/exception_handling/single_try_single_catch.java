package exception_handling;

public class single_try_single_catch {
	
	void arthematic_exception()     // in "ArithmeticException" is happen the particular number is divided by "0"
	
	{
		
	try                               // execute the programme without using try and catch method
	                                 // it shows the error is  "ArithmeticException"
	{	                             
		int a=10;
		int b=0;
		System.out.println(a/b);	
	}
		
	catch(ArithmeticException exp)     // after creating the try and catch method need to copy and paste the out put, within the method
	{                                 // and add the any variable example:- "exp" inside the method
		System.out.println("arthematic exception");
	}
	}
	
	
	
	void array_index_exception()      // in "ArrayIndexOutOfBoundsException" is happen,array boundery is exceed than fixed boundery
	{
	
	try                              //execute the programme without using try and catch method 
	{	                             // it shows the error is  "ArrayIndexOutOfBoundsException"
	   int mark[]= new int[5];
	   mark [0]=1;
	   mark [1]=2;
	   mark [2]=3;
	   mark [3]=4;
	   mark [4]=5;
	   mark [5]=6;
	   
	   System.out.println(mark[5]);
	   }
	   
	   
	   catch(ArrayIndexOutOfBoundsException exp)  //after creating the try and catch method need to copy and paste the out put, within the method
	   {                                        // and add the any variable example:- "exp" inside the method
	   System.out.println("array index boundery exception");
	   }
	}
	
  
	
	void null_pointer_exception()    //  in "null pointer exception" is happen finding the length for null value 
	                                
	{                              
	try 
	 {                                   //execute the programme without using try and catch method 
			                             // it shows the error is  "NullPointerException"
	   
	 String name= null;
	 
	 System.out.println(name.length());
	 
	 }
	 
	 catch(NullPointerException exp)      // after creating the try and catch method need to copy and paste the out put, within the method
	{                                   // and add the any variable example:- "exp" inside the method
	 
		  System.out.println("null pointer exception");
	 }
	 
   }
	
	
	
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub

		single_try_single_catch obj=new single_try_single_catch();
		obj.arthematic_exception();
		obj.array_index_exception();
		obj.null_pointer_exception();
		
	}

}
