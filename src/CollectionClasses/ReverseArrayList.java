package CollectionClasses;

import java.util.ArrayList;
import java.util.Collections;

public class ReverseArrayList {

	public static void main(String[] args)
	{
		ArrayList al=new ArrayList();
		al.add(5);
		al.add(3);
		al.add(40);
		al.add(7);
		al.add(10);
		System.out.println("Before reverse");
		for(Object obj:al)
		{
			System.out.println(obj+"\t");
			
		}
		Collections.reverse(al);
		System.out.println("\n After reverse");
		for(Object obj:al)
		{
			System.out.println(obj+"\t");
			
		}
		
	}

}
