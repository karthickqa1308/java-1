package arraylist;

import java.util.ArrayList;                     //  list (back ground programme in java) used to import from java default setting
import java.util.List;
import java.util.ListIterator;                 // list iterator(back ground programme in java) used to import from java default setting

public class list {

	
	void bus() {
		
		
		List <String> timeline = new ArrayList<>();                //list is derived from the line-3   //**derived from array
		
		
		timeline.add("raj");
		timeline.add("sam");
		timeline.add(null); 
		timeline.add("raj");									//** it allows null values
		timeline.add(null); 
		timeline.add("sam"); 
		timeline.add("rohit");                                        //** it allows duplicate values
		timeline.add("tom");
		
		System.out.println(timeline);

		
		ListIterator <String> multiverse = timeline.listIterator();      // object creation for above  allocated value
		
		 while(multiverse.hasNext())                                 //  (hasNext) is used to arrange the output in order way
		{
			System.out.println(multiverse.next());                   // avoid the "has" in out put
		}
		
		System.out.println("*********************************************************");
		 while(multiverse.hasPrevious())                             // (hasPrevious) is used to arrange the output in reverse order
		 {
			 
			 System.out.println(multiverse.previous());
		 }
		
		
			}
	
	
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub

		list obj = new list();
		obj.bus();
		
		
	}

}
