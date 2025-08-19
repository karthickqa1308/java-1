package statickeyword;

public class staticblock {
	
	
	void house()                                                         //method name1
	{
	String hall ="21x16";                                                //local veriable
	String kitchen="10x10";                                              //local veriable
	
	System.out.println(hall);
	System.out.println(kitchen);
	}
	
	void house2()                                                       //method name2
	{
		System.out.println("cbe");                                        //local veriable
	}
	
	
	static                                                               //static  block strong memory it gives priority during output
	{
		String name="siva";
		int mark =200;
		System.out.println(name);
		System.out.println(mark);
	}
	
	
	
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		staticblock admin=new staticblock();
		admin.house();
		admin.house2();
		
		

	}

}
