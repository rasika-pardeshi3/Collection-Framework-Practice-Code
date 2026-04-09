package CollectionExamples;

public class ObjectArrApp {

	public static void main(String[] args) {
		Object obj[]=new Object[5];
		obj[0]=100;
		obj[1]=false;
		obj[2]=23.7f;
		obj[3]=new java.util.Date();
		obj[4]="Hello Collection Framework";
		for(Object val:obj)
		{
			System.out.println(val);
		}
		
		// TODO Auto-generated method stub

	}

}
