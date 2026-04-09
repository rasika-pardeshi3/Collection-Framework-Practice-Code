package SetCollection;
import java.util.*;



public class LinkedHashSet 
{

	public static void main(String[] args) 
	{
	LinkedHashSet hs=new LinkedHashSet();
	hs.add(100);
	hs.add(200);
	hs.add(12);
	hs.add(8);
	hs.add(56);
	for(Object obj:hs)
	{
		System.out.println(obj);
	}
	}
}

	