package CollectionExamples;


import java.util.*;

public class BasicOperationOnVector {

	public static void main(String[] args) {
		
		Vector v=new Vector();
		do
		{
			System.out.println("1:Add New Element");
			System.out.println("2:View All Elements");
			System.out.println("3:Search Elemrnt BY Contains method");
			System.out.println("4:Search element By Imdex Of method");
			System.out.println("5:Search Element by get method");
			System.out.println("6:Count element by using size");
			System.out.println("7:replace element using index");
			Scanner xyz=new Scanner(System.in);
			System.out.println("Enter your choice");
			int choice = xyz.nextInt();
			switch(choice) {
			case 1:
			System.out.println("Enter value in vector");
			int value=xyz.nextInt();
			boolean b=v.add(value);
			if (b)
			{
				System.out.println("Element added in Vector");
			}
			else
			{
				System.out.println("Some problem is there.......");
			}
			break;
			case 2:
				Iterator i=v.iterator();
				while(i.hasNext()) {
				Object obj=i.next();
				System.out.println(obj);
					}
				break;
			case 3:
				System.out.println("Enter value for search");
			    value=xyz.nextInt();
			    b=v.contains(value);
			if (b)
			{
				System.out.println("Value found");
			}
			else
			{
				System.out.println("Value not found");
			}
			break;
			case 4:
				System.out.println("Enter value for search");
			    value=xyz.nextInt();
			    int index=v.indexOf(value);
			    if(index!=-1)
			    {
			    	System.out.println("Value found");
			    }
			    else
			    {
			    	System.out.println("Value not found");
			    }
			    break;
			case 5:
				System.out.println("Enter value for search");
			    value=xyz.nextInt();
			    index=v.indexOf(value);
			    if(index!=-1) 
			    {
				System.out.println("Value found "+v.get(index));
			    }
			else {
				System.out.println("Value not found");
			}
			break;
		case 6:
			System.out.println("Total element in vector is "+v.size());
			break;
		case 7:
			
			System.out.println("Enter value which we want to replace");
			int value1=xyz.nextInt();
			System.out.println("Enter value for replace");
			value=xyz.nextInt();
		    index=v.indexOf(value1);
		    if(index!=-1) {
		    	 v.set(index, value);
		    }
		    else {
		    	System.out.println("Value not found for replacement");
		    }
			break;
		
		default:
			System.out.println("Wrong choice");
		}
	} while (true);
		}
}


			
			
			    
				
			
			
			