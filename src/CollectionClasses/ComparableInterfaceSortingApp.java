package CollectionClasses;
import java.util.ArrayList;
import java.util.Collections;

class Employee implements Comparable
{
	private int id;
	private String name;
	private int sal;
	Employee()
	{
		
	}
	public Employee(int id ,String name, int sal)
	{
		this.id=id;
		this.name=name;
		this.sal=sal;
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
	public void setSal(int sal)
	{
		this.sal=sal;
	}
	public int getSal()
	{
		return sal;
	}
	@Override
	public int compareTo(Object o)
	{
		Employee e=(Employee)o;
		if(this.getId()>e.getId())
		{
			return 1;
		}
		else if(this.getId()<e.getId())
		{
			return -1;
		}
		else
		{
			return 0;
		}
	}
}

public class ComparableInterfaceSortingApp {

	public static void main(String[] args)
	{
	ArrayList al=new ArrayList();
	al.add(new Employee(11,"Rasika",60000));
	al.add(new Employee(15,"Ram",30000));
	al.add(new Employee(13,"sham",45000));
	al.add(new Employee(12,"Rajesh",65000));
	al.add(new Employee(14,"Ramesh",23000));
	System.out.println("Display the Employee Data");
	for (Object obj:al)
	{
		Employee e=(Employee)obj;
		System.out.println(e.getId()+"\t"+e.getName()+"\t"+e.getSal());
	}
	Collections.sort(al);
	System.out.println("Display Employee Data After Sorting");
	for(Object obj:al)
	{
		Employee e=(Employee)obj;
		System.out.println(e.getId()+"\t"+e.getName()+"\t"+e.getSal());
	}
	

	}

}
