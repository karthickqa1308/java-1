package inheritance_multi;

public class multi_son  extends multi_mother{
	void property3()
	{
		String name="cash";
		System.out.println(name);
		
	}
	
	
	void property6()
	{
		String name="cash";
		System.out.println(name);
		
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
		multi_son admin= new multi_son();
		admin.property3();
		admin.property2();
		admin.property1();
		admin.property();
		
		
		
		
	}

}
