package SetCollection;
import java.lang.*;
import java.util.NavigableSet;

public class TreeSetApplication {

	public static void main(String[] args) 
	{
		  TreeSet ts=new TreeSet();
		  ts.add(100);
		  ts.add(30);
		  ts.add(300);
		  ts.add(50);
		  ts.add(1000);
		  ts.add(2000);
		  ts.add(90);
		  System.out.println("Default arrangment is ");
		  for(Object obj:ts)
		  {
			  System.out.println(obj);
		  }
		  NavigableSet nav=ts.descendingSet();
		  System.out.println("Data Arrange in Descending order");
		  for(Object obj:nav)
		  {
			  System.out.println(obj);
		  }		 
	 }
}


	
