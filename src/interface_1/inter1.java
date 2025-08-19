package interface_1;

public interface  inter1 {                            //   1 in the interface we need to avoid  public (class) inter1
	                                                  //    2 we need to provide the  public (interface) inter1 this the right method
	
	
	                                                  // i) abstract method only declare inside the interface
	                                                 // ii) non abstract cannot be declare inside the interface
	
	
	 void houseloan();                               // here we need to declare the method first and next class only we define the method
	 
	void bikeloan ();
	
	 void personalloan();                            // no need to provide abstract before the method name
	
	

	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}

}
