package CollectionExamples;

import java.util.Vector;

public class MaxVectorApplication {

	public static void main(String[] args) 
	{
		Vector v= new Vector();
		v.add(100);
		v.add(700);
		v.add(300);
		v.add(400);
		v.add(500);
		int max=(int)v.get(0);
		for(Object obj:v)
		{
			if((int)obj>max)
			{
				max=(int)obj;
			}
		}
		System.out.printf("Maximum values is %d\n",max);
		// TODO Auto-generated method stub

	}

}
