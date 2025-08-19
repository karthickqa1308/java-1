package forloop;

public class assending_desending {

	void bank()
	{
		int mark[] = {30,20,50,10,60,80,70};
		int temp;
		for(int a=0;a<=6;a++)
		{
			for(int b=a+1;b<=6;b++)
			{
				if(mark[a]>mark[b])             // mistaking area a>b not use it ,use mark[a]>mark[b]
				{
					temp =mark[a];   // mistaking area first temp and last temp
					mark[a]=mark[b];
					mark[b]= temp;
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

		assending_desending obj = new assending_desending();
		obj.bank();
	}

}
