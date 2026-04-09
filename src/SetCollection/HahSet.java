package SetCollection;

import java.util.HashSet;

public class HahSet {

	public static void main(String[] args) 
	{
		HashSet hs=new HashSet();
		hs.add(10);
		hs.add(50);
		hs.add(20);
		hs.add(100);
		hs.add(5000);
		hs.add(70000);
		hs.add(90000);
		for(Object obj:hs)
		{
			System.out.println(obj);
		}
		

	}

}
