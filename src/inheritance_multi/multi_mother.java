package inheritance_multi;

public class multi_mother  extends multi_father{
	void property2()
	{
		String name="aggr land";
		System.out.println(name);
		
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
		multi_mother admin= new multi_mother();
		admin.property2();
		admin.property1();
		admin.property();
		
		
		
		
	}

}
