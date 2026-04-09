package CollectionClasses;
import java.util.*;
import java.util.Comparator;
class Product
{
	private int id;
	private String name;
	private int price;
	public Product(int id, String name, int price) 
	{
		this.id=id;
		this.name=name;
		this.price=price;
	}
		
	public void setId(int id)
	{
		this.id=id;
	}
	public int getId()
	{
		return id;
	}
	public void setName(String name)
	{
		this.name=name;
	}
	public String getName()
	{
		return name;
	}
	public void setPrice(int price)
	{
		this.price=price;
	}
	public int getPrice()
	{
		return price;
	}
}
class SortProductById implements Comparator
{
		@Override
		public int compare(Object o1, Object o2) 
		{
			Product p1=(Product)o1;
			Product p2=(Product)o2;
			if(p1.getId()>p2.getId())
			{
				return 1;
			}
			else if(p1.getId()<p2.getId())
			{
				return -1;
			}
			else
			{
				return 0;
			}
			}
		}
class SortProductByPrice implements Comparator
{

	@Override
	public int compare(Object o1, Object o2)
	{
		Product p1=(Product)o1;
		Product p2=(Product)o2;;
		if(p1.getPrice()>p2.getPrice())
		{
			return 1;
		}
		else if(p1.getPrice()<p2.getPrice())
		{
			return -1;
		}
		else {
			return 0;
		}
	}
	
}
		
public class ComparatorInterfaceSortingApp {

	public static void main(String[] args)
	{
	Product p1=new Product(1,"ABC",30000);
	Product p2=new Product(3,"MNO",23000);
	Product p3=new Product(5,"PQR",6000);
	Product p4=new Product(4,"XYZ",70000);
	Product p5=new Product(2,"STV",12000);
	ArrayList al=new ArrayList();
	al.add(p1);
	al.add(p2);
	al.add(p3);
	al.add(p4);
	al.add(p5);
	System.out.println("Display Data Without Sorting");
	for(Object obj:al)
{
	Product p=(Product)obj;
	System.out.println(p.getId()+"\t"+p.getName()+"\t"+p.getPrice());
}
	Scanner xyz=new Scanner (System.in);
	System.out.println("1:Sort Product By Id");
	System.out.println("2:Sort Product By  Price");
	System.out.println("Enter your Choice");
	int choice=xyz.nextInt();
	switch(choice)
	{
	case 1:
		SortProductById prodById=new SortProductById();
		Collections.sort(al,prodById);
		break;
	case 2:
		SortProductByPrice prodByPrice=new SortProductByPrice();
		Collections.sort(al,prodByPrice);
		break;
		default:
			System.out.println("Wrong choice");
	}
	System.out.println("Display Data With Sorting");
	for(Object obj:al)
	{
		Product p=(Product)obj;
		System.out.println(p.getId()+"\t"+p.getName()+"\t"+p.getPrice());
	}
	}
}

