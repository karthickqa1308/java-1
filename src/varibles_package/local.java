package varibles_package;

public class local {

	
	void address()
	{
		String branch1 ="FLUIDIN";		
		String address="173 chinnaveetampatti";
		String address2="coimbatore-641103";
		String phonenumber ="9944263799";
		String gstnumber="1121525235266335";
		
		System.out.println("Branch1"+" =  "+branch1);
		System.out.println("address"+" =  "+address);
		System.out.println("address"+" =  "+address2);
		System.out.println("phonenumber"+" =  "+phonenumber);
		System.out.println("gstnumber"+" =  "+gstnumber);
		
	}
	
	void manager()
	{
		String generalmanager="shivam.m";
		String employeeid ="51748100";	
		String emailid="sivam_m@gmil.com";
		int salary =175000;
		int medicalinsurance=3500;
		int PF=4000;
		int Tax=7000;
		
		
		System.out.println("generalmanager"+" =  "+generalmanager);	
		System.out.println("employee id"+" =  "+employeeid);	
		System.out.println("email id"+" =  "+emailid);	
		System.out.println("salary"+" =  "+salary);
		System.out.println("medicalinsurance"+" =  "+medicalinsurance);
		System.out.println("PF"+" =  "+PF);
		System.out.println("Tax"+" = "+Tax);
		System.out.println("total salary on-hand="+(salary-medicalinsurance-PF-Tax));
	
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		local companyaddress=new local();
		companyaddress.address();
		
		companyaddress.manager();
	
	}

}
