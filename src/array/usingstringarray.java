package array;

public class usingstringarray {

	
	void array()
	{
		String[]name=new String[6];
				
		name[0]="raj";
		name[1]="somu";
		name[2]="raghu";
		name[3]="sanju";
		name[4]="madan";
		name[5]="ram";
		
		
		for(int a=0;a<6;a++)
		{
			System.out.println(name[a]);
		}
			
			
	}
	
	
	
	
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub

		usingstringarray obj=new usingstringarray();
		obj.array();
		
	}

}
