package parctice2;

import practicesession.calculation;

public class execution
{

	public void name() 
	{
		int a=100;
		int b = 150;
		int total = calculation.add(a,b);
		System.out.println(total);
	
	}
	
	public static void main(String[] args)
	{
		execution obj2 = new execution();
		obj2.name();

	}

}
