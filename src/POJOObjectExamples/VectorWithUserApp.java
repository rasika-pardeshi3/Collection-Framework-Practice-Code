package POJOObjectExamples;

import java.util.Vector;

class Employee
{
	private int id;
	private String name;
	private int sal;

public Employee(String name,int id,int sal)
{
	this.name=name;
	this.id=id;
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
}

public class VectorWithUserApp {

	public static void main(String[] args) 
	{
		Vector v=new Vector();
		Employee emp1=new Employee("ABC",1,20000);
		Employee emp2=new Employee("XYZ",2,50000);
		Employee emp3=new Employee("PQR",3,58000);
		Employee emp4=new Employee("LMN",4,33000);
		Employee emp5=new Employee("STQ",5,32500);
		v.add(emp1);
		v.add(emp2);
		v.add(emp3);
		v.add(emp4);
		v.add(emp5);
		System.out.printf("Display All Data of Employee \n");
		for(Object obj:v)
		{
			Employee emp=(Employee)obj;
			System.out.printf(emp.getId()+"\t"+emp.getName()+"\t"+emp.getSal());
		}
	}
}


