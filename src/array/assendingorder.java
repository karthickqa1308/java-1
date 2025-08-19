package array;

public class assendingorder {
	
	
	
	
	void assending()
	{
		
	 int temp;
	 
	 int mark []= {51,72,4,15,8,37,99,5};
	 
	 for(int a=0;a<=7;a++)
	   {
		  for(int b=a+1;b<=7;b++) 
		    {
			
			if(mark[a]>mark[b])
			{
				temp=mark[a];
				mark[a]=mark[b];
				mark[b]=temp;
				
			}
			
			
		   }
	   }
	
	for (int a=0;a<=7;a++)
	{
		
	System.out.print(mark[a]+" ");	
	}
	
		
	 }
	 
	 
	public static void main(String[] args) {
		// TODO Auto-generated method stub

		assendingorder obj=new assendingorder();
		obj.assending();
		
	}

}
  