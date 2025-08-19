package forloop;

import forloop.primenumber;

public class primenumber {

		
		void prime1() 
		{
			
		
		for(int a=2;a<=50;a++)  
			
		{
			int c=0;                               
			
			
		  for(int b=2;b<a;b++ )  
			{                                     
				if(a%b==0)  
											     
				{
					c++;                             
				}
							
		    }
				
			if(c==0) 
			{
			System.out.print(a+" ");
			}
		}
		
		}
		
		public static void main(String[] args) {
			// TODO Auto-generated method stub

			primenumber obj=new primenumber();
			obj.prime1();
			
		}

}
