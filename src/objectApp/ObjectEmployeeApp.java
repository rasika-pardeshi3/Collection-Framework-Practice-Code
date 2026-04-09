package objectApp;

import java.util.LinkedHashSet;

class Employee extends Object
{
	private int id;
	private String name;
	public Employee(int id, String name)
	{
		this.id=id;
		this.name=name;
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
	public boolean equals(Object obj)
	{
		Employee e=(Employee)obj;
		if(this.id==id&&this.name.equals(e.name))
		{
			return true;
		}
		else
		{
			return false;
		}
	}
	public int hashCode()
	{
		return id*1000;
	}
}

public class ObjectEmployeeApp {

	public static void main(String[] args) 
	{
	LinkedHashSet<Employee> hs=new LinkedHashSet<Employee>();
	hs.add(new Employee(1,"ABC"));
	hs.add(new Employee(2,"PQR"));
	hs.add(new Employee(3,"XYZ"));
	hs.add(new Employee(1,"ABC"));
	hs.add(new Employee(2,"PQR"));
	System.out.println("Display data from set collection");
	for(Employee e:hs)
	{
		System.out.println(e.getId()+"\t"+e.getName()+"\t"+System.identityHashCode(e));
	}
		
	
	
	}

}
