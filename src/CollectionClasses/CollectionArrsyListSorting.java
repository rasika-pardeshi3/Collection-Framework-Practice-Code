package CollectionClasses;

import java.util.ArrayList;
import java.util.Collections;

public class CollectionArrsyListSorting {

	public static void main(String[] args) 
	{
	ArrayList al=new ArrayList();
	al.add(2);
	al.add(7);
	al.add(5);
	al.add(9);
	al.add(1);
	System.out.println("Before sorting");
	for (Object obj:al)
	{
		System.out.println(obj);
	}
	Collections.sort(al);
	System.out.println("After Sorting");
	for(Object obj:al)
	{
		System.out.println(obj);
		
	}
	
	}

}
