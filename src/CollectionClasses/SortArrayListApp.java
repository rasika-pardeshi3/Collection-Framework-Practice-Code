package CollectionClasses;
import java.util.ArrayList;
import java.util.Collections;

public class SortArrayListApp {

	public static void main(String[] args) 
	{
		ArrayList al=new ArrayList();
		al.add(3);
		al.add(8);
		al.add(10);
		al.add(200);
		al.add(30);
		al.add(2);
		al.add(6);
		Object objMax=Collections.max(al);
		Object objMin=Collections.min(al);
		System.out.println("Max Value from Collection  "+objMax);
		System.out.println("Min Value from Collection  "+objMin);
		

	}

}
