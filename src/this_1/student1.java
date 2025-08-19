package this_1;

public class student1 {

	int pincode;                      // variable Declaration only done , variable initialization is not done ex:-   =100;   
	String name;                      //variable Declaration only done , variable initialization is not done ex:-   ="raj"; 
	String name2;                      // variable Declaration only done ,variable initialization is not done ex:-   ="shan";
	
	
	void method1(int pincode,String name,String name2) 
	{    											// variable declaration done inside the parameter
		
		
		this.pincode=pincode;                // this keyword used under the parameter declared method only
         this.name=name;
         
         this.name2=name2;
		
	System.out.println(pincode);
	
	System.out.println(name);
		
	System.out.println(name2);
	
	
	}
	

	
	
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub

		student1 obj=new student1();
		
		obj.method1(655103,"SAM","TOM");

	

		
	}

}
