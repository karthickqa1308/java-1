package final_keyword;

public class finalkeyword {
		
	
	final void logon()
	{
		String name= "raj";
		String name2= "raghu";
	
				
		
		System.out.println(name);
		System.out.println(name2);
		
	}
	
	
	void logon2()
	{
		
		String name= "raj";
		String name2= "raghu";
		String name3= "seenu";
		
		System.out.println(name);
		System.out.println(name2);
		System.out.println(name3);
	}

	

	 void loop()
	{
	   int mark=100;
	   int mark2=101;
	    mark++;
	    mark++;
	    mark++;
	
		System.out.println(mark);
	    System.out.println(mark2);
	}
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		finalkeyword obj=new finalkeyword();
		obj.logon();
		obj.loop();
		obj.logon2();
		
	}

}
