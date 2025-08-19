package varibles_package;

public class global_variable {
	
	String school ="ssvm";                                                   //global veriable
	
	void house()                                                         //method name1
	{
	String name ="tom";                                                //local veriable
	                                                                    //local veriable
	
	System.out.println(name);
	
	}
	
	void house2()                                                       //method name2
	{
		System.out.println(school);                                        //local veriable
	}
	

	
	
	public static void main(String[] args) {                            //main method
		// TODO Auto-generated method stub
                                                                        //() =>method signture
		global_variable obj=new global_variable();              //syntex = classname object =memory classname ();
		obj.house();                                            //object.method name 1();
		obj.house2();	                                        //object.method name2();
	}

}
