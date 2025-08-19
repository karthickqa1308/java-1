package this_1;

public class student {
	
	
void schooldetails() 
{
	
		
		String address="ram nagr";
		int pincode=641013;
		
		System.out.println("school detailes -"+address);
		System.out.println("school detailes -"+pincode);
			
		
	} 
	
	
	
	void studentdetais1() 
	{
		
		String Studentname="tom";
		int roll=23;
		
		System.out.println("student 1 (name) -"+Studentname);
		System.out.println("student 1 (roll)-"+roll);
	
		schooldetails() ;
		
		
		System.out.println("**************************************************************************");
		
	}
	
	
	
	void studentdetais2() 
	{
		
		String Studentname="sam";
		int roll=24;
		
		System.out.println("student 2 (name) -"+Studentname);
		System.out.println("student 2 (roll) -"+roll);
		
		this. schooldetails() ;
		System.out.println("**************************************************************************");	
	}
	
	
	
	

	public static void main(String[] args)
		{
		

		
		student obj =new student();
		obj.studentdetais1();
	   obj.studentdetais2();
		
		
		}

}
