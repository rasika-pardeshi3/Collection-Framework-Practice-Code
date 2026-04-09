package CollectionExamples;

import java.util.Vector;

public class forLoop {

	public static void main(String[] args) 
	{
	Vector v=new Vector();
	v.add(100);
	v.add(200);
	v.add(300);
	v.add(400);
	for(int i=0;i<v.size();i++)
	{
		Object obj=v.get(i);
		System.out.println(obj);
		
	}

	}

}
