package list;

import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;

public class list {

	void listused()
	{
	
		List <String> name=new ArrayList<>(); // i) List "L" should be in upper case & ArrayList "A and L" Should be in upper case
		name.add("somu");                    //  ii) list is imported on above , array list is imported above
		name.add("raghu");                   //add is a key word
		name.add("raju");
		name.add(null);
		name.add("sham");
		name.add(null);
		name.add("raju");
		name.add("somu");
		
		System.out.println(name);
		
		ListIterator<String>address=name.listIterator (); // list iterator imported above, this is the syntex used for ready for navigate
		
		
		while( address.hasNext())                      //front to back  action for programme printing in output
		{
			
			System.out.println(address.next());
		}
		
		while(address.hasPrevious())                   //back to front action for programme printing in output
			
		{
			
			System.out.println(address.previous());
		}
		
	}
	
	
	
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub

		list obj=new list();
		obj.listused ();
		
		
	}

}
