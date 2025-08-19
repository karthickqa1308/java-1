package inheritance_multi;

public class multi_father  extends multi_grandfather{
	void property1()
	{
		String name="site";
		System.out.println(name);
		
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
		multi_father admin= new multi_father();
		admin.property1();
		admin.property();
		
		
	}

}
