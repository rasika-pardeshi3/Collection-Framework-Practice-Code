package CollectionExamples;

import java.util.Vector;

public class AscendingVecrorApp {

	public static void main(String[] args) 
	{
		Vector v= new Vector();
		v.add(10);
		v.add(5);
		v.add(8);
		v.add(50);
		v.add(2);
		System.out.printf("Before Sorting");
		for (Object obj:v)
		{
			System.out.printf(obj+"\t");
		}
		for(int i=0;i<v.size();i++)
		{
			for(int j=i+1; j<v.size();j++)
			{
				Object prev=v.get(i);
				Object next=v.get(j);
				if((int)prev>(int)next)
{

	v.set(i, next);
	v.set(j, prev);
}
			}
		}
		System.out.printf("\nAfter Sorting");
		for(Object obj:v)
		{
			System.out.printf(obj+"\t");
		}
	}
}
			
			
	

			
			
			
			
			
			
			
		