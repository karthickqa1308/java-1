package forloop;

public class findingduplicate {
	
	
	void duplicate() 
	{
		
		String [] name= {"raj","sam","sanju","raj","raghu","sam","tom","sanju"};
		
		/*for (int a=0;a<7;a++)
		{
			System.out.print(name[a]+ " ");
			
			
		} */
		
		
		System.out.println( "***************************");
		
		for (int b=0;b<=7;b++)
		{
			
			for (int c=b+1;c<=7;c++)
			{
				
				if(name[b]==name[c])
				{
					System.out.println(name[b]);
				}
			}
			
		}
		
		
		
	}
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
		
		findingduplicate obj=new findingduplicate();
		obj.duplicate();
	}

}
