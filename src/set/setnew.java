package set;

import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

public class setnew {

	
	void setexp()
	{
	
		Set <String>timeline = new HashSet<>();
		timeline.add("raj");
		timeline.add("rohit");
		timeline.add("sam");
		timeline.add("sanju");
		timeline.add("raj");
		timeline.add(null);  //in out put it allows only one null
		timeline.add(null);
		timeline.add("sam");   // duplicate values not allowed
		
		System.out.println(timeline);
		
		
		Iterator<String> multiverse=timeline.iterator();
		
		while(multiverse.hasNext())
		{
			System.out.println(multiverse.next());// avoid the "has" in system output
		}
		
		
	}
	
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
		setnew obj=new setnew();
		obj.setexp();
	}

}
