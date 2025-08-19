package abstract_1;

public class normal extends abs {

	void student()                         //abstract method need to define in child class
	{     
		int number=100;
		System.out.println(number);
		
	
	
}
	
	
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub

		normal admin= new normal();
		admin.student();
		
		admin.school();
		
	}

}
