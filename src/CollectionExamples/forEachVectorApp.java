package CollectionExamples;

import java.util.Vector;

public class forEachVectorApp {

	public static void main(String[] args)
	{
		Vector v= new Vector();
		v.add(100);
		v.add(200);
		v.add(300);
		v.add(400);
		v.add(500);
		v.forEach((t)->System.out.println(t));

	}

}
