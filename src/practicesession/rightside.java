package practicesession;

public class rightside {

	void bas()
	{
	for(int a=1;a<=5;a++)
		{
	for(int b=5;b>a;b--)
	{
		System.out.print(" ");		
	}
	for(int s=1;s<=a;s++)
	{
		System.out.print("*");
	}
	
	System.out.println();
	}
	}
	
	void mas()
	{
		for(int a=1;a<=5;a++)
			{
		for(int b=1;b<=a-1;b++) // -1 added in condition for avoiding the five space in programm
		{
			System.out.print(" ");		
		}
		for(int s=5;s>=a;s--)
		{
			System.out.print("*");
		}
		
		System.out.println();
		}
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		rightside obj=new rightside ();
		obj.bas();
		obj.mas();
		
	}

}
