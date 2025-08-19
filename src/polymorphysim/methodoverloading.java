package polymorphysim;

public class methodoverloading {
	
	                                                              
	void lab(String name , int mark)                             // method name same
	{                                                            
		System.out.println(name);                                 // it contains two parameters (or)arguments
		System.out.println(mark);                                // parameter should be in unique & method name should be different
	}
	
	void lab(String name , int mark,int rank)                    //method name same 
	{
		System.out.println(name);                                //it contains three parameters (or)arguments
		System.out.println(mark);
		System.out.println(rank);
		
	}
	
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub

	
		methodoverloading admin=new methodoverloading();
		
		admin.lab("sanju",70);                               //object name should be same but it contain two parameter should be different 
		
		admin.lab("shiva",60,1);                            //object name should be same but it contain three parameter should be different
		
	}

}
