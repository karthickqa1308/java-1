package statickeyword;

public class staticmethod {
	
	static int a= 10;                            // only able to provide the static variable as global or instant only
	
			int b= 11;
	static void movie()                          // unable to provide the static variable inside static method
	
	{
		int alpha=100;
		int beta=200;
		alpha++;
		alpha++;
	//	b++;
		
		
		System.out.println("static method"+alpha);
		System.out.println("Static method"+beta);
		System.out.println(a);
		
	}
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		movie();                                       //with out creation of object, we can execute result by using method name 
		
		
	}
}
