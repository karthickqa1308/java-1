package practicesession;

public class part {
	
	void mark()
	{	
		int mark  []= {10,11,9,12,7,17,20};
	int temp;
	
	for(int a=0;a<=6;a++)
	{
		
		for (int b=a+1;b<=a;b++)
		{
			if (mark [a]>mark[b])
			{
				 temp = mark[b];
				mark[a] = mark[b];
				mark[b]=temp;
			}
			
		}
	}
	for(int a=0;a<=6;a++)
	{
		System.out.print(mark[a]+" ");	
	}
	
	}
	

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		part obj = new part();
		obj.mark();
	}

}
