 package constructor;

public class parameterconstructor {

	parameterconstructor(String name,int mark)                 //method 1    //it contains two variable inside the parameter
	{
		System.out.println(name);
		System.out.println(mark);
	}
	
	parameterconstructor(String name,int mark,int pin)            //method 2   //it contains three variables in side the parameter         
	                                                                    //data type must be unique for each and every method
	{
		System.out.println(name);
		System.out.println(mark);
		System.out.println(pin);
		
	}
	
	
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		parameterconstructor admin=new parameterconstructor("rdj",90);
		parameterconstructor admin1=new parameterconstructor("chrish",90,20);      //object must be unique for parameter constructor
	    
		
		
	}
	

}
