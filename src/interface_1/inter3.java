package interface_1;

public  class inter3 implements inter2,inter1 {
	

public void	houseloan()                    //  i) here we need to define the method, what are the method declare in previous interface class
	{                                     //  ii) need to use public before interface method 
		String name ="raj";
		System.out.println(name);
	}
	
public void	bikeloan()                                 
	{
		String name ="guru";
		System.out.println(name);
		
	}
	
	public void persoalloan()
	{
		
		String name ="siva";
		System.out.println(name);
	}
	
	public void personalloan() {
		
		
	}
	public void agricultureloan()
	{
		String name="deva";
		System.out.println(name);
		
	}
	
	
public void loan() {
	
	System.out.println(" iam loan");
	
}
		
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		inter3 admin = new inter3 ();
		admin.houseloan();
		admin.bikeloan();
		admin.persoalloan();
		admin.loan();
		admin.industrialloan();
		admin.agricultureloan();
		
		

	}

	
	


}
