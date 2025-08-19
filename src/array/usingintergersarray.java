package array;

public class usingintergersarray {
	
	void ary()
	{
		/*int []mark=new int[5];       // integers array[] reference variable = new(memory0 integers [5]
		mark[0]=100;                 // it is used to carry the multiple variable
		mark[1]=200;
		mark[2]=300;
		mark[3]=400;
		mark[4]=500;*/
		
		int mark[]= {100,200,300,400,500};
		
		for(int a=0;a<=4;a++)        // for loop -> is used to print the array values
		{
			
			System.out.println(mark[a]);    //in this place only we link the array and for loop
		}
	}
	
	
	
	
	

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		usingintergersarray obj=new usingintergersarray();
		obj.ary();
		

	}

}
