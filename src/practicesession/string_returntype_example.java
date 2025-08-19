package practicesession;

public class string_returntype_example {
	/*void good()
	{
		System.out.println("raj");
	}*/
	
	
	String bad() 
	{
		return "kumar";
		
		
		
	
	}
	
	
	

	public static void main(String[] args)
	{
		// TODO Auto-generated method stub

		string_returntype_example obj = new  string_returntype_example();
		String name= obj.bad();
		System.out.println(name);
		
	}

}
