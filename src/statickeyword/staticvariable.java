package statickeyword;

public class staticvariable {
	int tokena=100;
	static int tokenb=95;                                   //static variable can  be provide as both (instant or global) and local
	static int tokenc=4;
	
	
	void dental()
	{
		
		tokena++;
		tokenb++;
		
		tokenb++;
		
		System.out.println("first"+" a "+tokena);
		System.out.println("first"+" b "+tokenb);
		
	}

	void dental1()
	{
		tokena++;
		tokena++;
		
		tokenb++;
		tokenc++;
		tokenc++;
		
		
		System.out.println("second"+" a "+tokena);
		System.out.println("second"+" b"+ tokenb);
		System.out.println("second"+" c "+tokenc);
	}

	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		staticvariable recp=new staticvariable();
		recp.dental();
		recp.dental();
		recp.dental1();
		recp.dental1();
		
		}

}
