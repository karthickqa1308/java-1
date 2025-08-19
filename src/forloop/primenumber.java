package forloop;

public class primenumber {

	
	void prime1() 
	{
		
	
	for(int a=0;a<=50;a++)   //(outer for)
		
	{
		int c=0;                                //  if condition passed means "c" becomes"1" and for loop failed means "c" becomes "0" 
		
		
	  for(int b=2;b<a;b++ ) //(inner for)    //    inner for  = (b<a)  ( for loop runs continuously until condition get failed)
		{                                     //     {
			                                  //    i)    if condition 1 (inside the for loop)
									          //      }
			
			if(a%b==0)  //(if 1 inside the inner for)  //    ii)     if condition 1 is fail means--> go to for loop & increment is happen 
										      //     again come to if condition and compare the value this cycle happen until loop break
			{
				c++;                             
			}
						
	    }
			
		if(c==0) // (if 2 inside the main for)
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
