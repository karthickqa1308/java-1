package polymorphysim;

public class overridingteacher {
	void fees(int roll,String name)             //decalard inside  the parameter
	{
		System.out.println(roll);                 
		System.out.println(name);
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		overridingteacher admin=new overridingteacher();    //original class name 
	 admin.fees(101,"ram");                                 //arguments                          
	   
	   overridingstudent admin1=new overridingstudent();   // this class name  is called from the another class
	                                                       
	   admin1.fees(1000,"raj");                            //arguments
		
	}

}
