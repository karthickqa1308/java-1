package lader_if_elseif;

public class schoolmarkingsystem {
	
	
	int mark= 71;
	
	void school()
	{
		if(mark>=50 && mark <=60)
		{
			System.out.println("grade-d");
		}
		
		else if (mark>60 && mark <=70)
		{
			System.out.println("grade-c");
			
		}
		
		else if (mark>70 && mark<=80)
		
		{
			System.out.println("grade-b");
		}
		
		
		else if (mark>80 && mark<=90)
		{
			System.out.println("grade-a");
		}
		
		
		else if(mark>90 && mark<=100)
		{
			System.out.println("grade-O");
		}
		
		else if(mark>=101 && mark<=1000000000)
		{
			System.out.println("error-plese enter the valid mark");
		}
		
		
		else if(mark<=-1 && mark>=-1000000000)
		{
			System.out.println("error-plese enter the valid mark -");	
		}
		
		else if(mark>=0 && mark<=49)
		{
			System.out.println("sorry to inform you are fail");	
		}
		
		
		
		}
	
	
	

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		schoolmarkingsystem admin=new schoolmarkingsystem();
		admin.school();
		
	}

}
