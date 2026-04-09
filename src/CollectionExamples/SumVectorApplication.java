package CollectionExamples;

import java.util.Vector;

public class SumVectorApplication {

	public static void main(String[] args) {
		Vector v= new Vector();
		v.add(100);
		v.add(200);
		v.add(300);
		v.add(400);
		v.add(500);
		int sum=0;
		for(Object obj:v)
		{
			sum = sum + (int)obj;
			}
		System.out.printf("Sum of all value is %d\n ",sum);
		
		// TODO Auto-generated method stub

	}

}
